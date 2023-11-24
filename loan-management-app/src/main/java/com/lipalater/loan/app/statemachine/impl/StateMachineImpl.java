package com.lipalater.loan.app.statemachine.impl;


import com.lipalater.loan.app.statemachine.State;
import com.lipalater.loan.app.statemachine.StateMachine;
import com.lipalater.loan.app.statemachine.Transition;
import com.lipalater.loan.app.statemachine.Visitor;
import com.lipalater.loan.app.statemachine.builder.FailCallback;
import com.lipalater.loan.app.statemachine.exception.StateMachineException;
import java.util.List;
import java.util.Map;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

/**
 * For performance consideration, The state machine is made "stateless" on purpose. Once it's built,
 * it can be shared by multi-thread
 * <p>
 * One side effect is since the state machine is stateless, we can not get current state from State
 * Machine.2020-02-07 5:40 PM
 */
@Slf4j
public class StateMachineImpl<S, E, C> implements StateMachine<S, E, C> {

  private final Map<S, State<S, E, C>> stateMap;
  @Setter
  private String machineId;
  @Setter
  private boolean ready;

  @Setter
  private FailCallback<S, E, C> failCallback;

  public StateMachineImpl(Map<S, State<S, E, C>> stateMap) {
    this.stateMap = stateMap;
  }

  @Override
  public boolean verify(S sourceStateId, E event) {
    isReady();

    State<S, E, C> sourceState = getState(sourceStateId);

    List<Transition<S, E, C>> transitions = sourceState.getEventTransitions(event);

    return transitions != null && !transitions.isEmpty();
  }

  @Override
  public S fireEvent(S sourceStateId, E event, C ctx) {
    isReady();
    Transition<S, E, C> transition = routeTransition(sourceStateId, event, ctx);

    if (transition == null) {
      log.debug("There is no Transition for " + event);
      failCallback.onFail(sourceStateId, event, ctx);
      return sourceStateId;
    }

    return transition.transit(ctx, false).getId();
  }

  private Transition<S, E, C> routeTransition(S sourceStateId, E event, C ctx) {
    State<S, E, C> sourceState = getState(sourceStateId);

    List<Transition<S, E, C>> transitions = sourceState.getEventTransitions(event);

    if (transitions == null || transitions.isEmpty()) {
      return null;
    }

    Transition<S, E, C> transit = null;
    for (Transition<S, E, C> transition : transitions) {
      if (transition.getCondition() == null) {
        transit = transition;
      } else if (transition.getCondition().isSatisfied(ctx)) {
        transit = transition;
        break;
      }
    }

    return transit;
  }

  private State<S, E, C> getState(S currentStateId) {
    State<S, E, C> state = StateHelper.getState(stateMap, currentStateId);
    if (state == null) {
      showStateMachine();
      throw new StateMachineException(currentStateId + " is not found, please check state machine");
    }
    return state;
  }

  private void isReady() {
    if (!ready) {
      throw new StateMachineException("State machine is not built yet, can not work");
    }
  }

  @Override
  public String accept(Visitor visitor) {
    StringBuilder sb = new StringBuilder();
    sb.append(visitor.visitOnEntry(this));
    for (State<S, E, C> state : stateMap.values()) {
      sb.append(state.accept(visitor));
    }
    sb.append(visitor.visitOnExit(this));
    return sb.toString();
  }

  @Override
  public void showStateMachine() {
    SysOutVisitor sysOutVisitor = new SysOutVisitor();
    accept(sysOutVisitor);
  }

  @Override
  public String generatePlantUML() {
    PlantUMLVisitor plantUMLVisitor = new PlantUMLVisitor();
    return accept(plantUMLVisitor);
  }

  @Override
  public String getMachineId() {
    return machineId;
  }

}
