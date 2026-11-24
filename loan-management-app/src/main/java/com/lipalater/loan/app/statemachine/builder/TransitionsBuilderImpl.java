package com.lipalater.loan.app.statemachine.builder;

import com.lipalater.loan.app.statemachine.Action;
import com.lipalater.loan.app.statemachine.Condition;
import com.lipalater.loan.app.statemachine.State;
import com.lipalater.loan.app.statemachine.Transition;
import com.lipalater.loan.app.statemachine.impl.StateHelper;
import com.lipalater.loan.app.statemachine.impl.TransitionType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * TransitionsBuilderImpl
 */
public class TransitionsBuilderImpl<S, E, C> extends AbstractTransitionBuilder<S, E, C> implements
    ExternalTransitionsBuilder<S, E, C> {

  /**
   * This is for fromAmong where multiple sources can be configured to point to one target
   */
  private List<State<S, E, C>> sources = new ArrayList<>();

  private List<Transition<S, E, C>> transitions = new ArrayList<>();

  public TransitionsBuilderImpl(Map<S, State<S, E, C>> stateMap, TransitionType transitionType) {
    super(stateMap, transitionType);
  }

  /**
   * 变长参数只用于遍历，不会被当作数组保存或暴露，因此不存在堆污染风险。
   */
  @Override
  @SuppressWarnings("unchecked")
  public From<S, E, C> fromAmong(S... stateIds) {
    for (S stateId : stateIds) {
      sources.add(StateHelper.getState(super.stateMap, stateId));
    }
    return this;
  }

  @Override
  public On<S, E, C> on(E event) {
    for (State<S, E, C> source : sources) {
      Transition<S, E, C> transition = source.addTransition(event, super.target,
          super.transitionType);
      transitions.add(transition);
    }
    return this;
  }

  @Override
  public When<S, E, C> when(Condition<C> condition) {
    for (Transition<S, E, C> transition : transitions) {
      transition.setCondition(condition);
    }
    return this;
  }

  @Override
  public void perform(Action<S, E, C> action) {
    for (Transition<S, E, C> transition : transitions) {
      transition.setAction(action);
    }
  }
}
