package com.lipalater.loan.app.statemachine.impl;


import com.lipalater.loan.app.statemachine.Action;
import com.lipalater.loan.app.statemachine.Condition;
import com.lipalater.loan.app.statemachine.State;
import com.lipalater.loan.app.statemachine.Transition;
import com.lipalater.loan.app.statemachine.exception.StateMachineException;
import lombok.extern.slf4j.Slf4j;

/**
 * TransitionImpl This should be designed to be immutable, so that there is no thread-safe risk
 */
@Slf4j
public class TransitionImpl<S, E, C> implements Transition<S, E, C> {

  private State<S, E, C> source;

  private State<S, E, C> target;

  private E event;

  private Condition<C> condition;

  private Action<S, E, C> action;

  private TransitionType type = TransitionType.EXTERNAL;

  @Override
  public State<S, E, C> getSource() {
    return source;
  }

  @Override
  public void setSource(State<S, E, C> state) {
    this.source = state;
  }

  @Override
  public E getEvent() {
    return this.event;
  }

  @Override
  public void setEvent(E event) {
    this.event = event;
  }

  @Override
  public void setType(TransitionType type) {
    this.type = type;
  }

  @Override
  public State<S, E, C> getTarget() {
    return this.target;
  }

  @Override
  public void setTarget(State<S, E, C> target) {
    this.target = target;
  }

  @Override
  public Condition<C> getCondition() {
    return this.condition;
  }

  @Override
  public void setCondition(Condition<C> condition) {
    this.condition = condition;
  }

  @Override
  public Action<S, E, C> getAction() {
    return this.action;
  }

  @Override
  public void setAction(Action<S, E, C> action) {
    this.action = action;
  }

  @Override
  public State<S, E, C> transit(C ctx, boolean checkCondition) {
    log.debug("Do transition: " + this);
    this.verify();
    if (!checkCondition || condition == null || condition.isSatisfied(ctx)) {
      if (action != null) {
        action.execute(source.getId(), target.getId(), event, ctx);
      }
      return target;
    }

    log.debug("Condition is not satisfied, stay at the " + source + " state ");
    return source;
  }

  @Override
  public final String toString() {
    return source + "-[" + event.toString() + ", " + type + "]->" + target;
  }


  @Override
  public boolean equals(Object anObject) {
    if (anObject instanceof Transition<?, ?, ?> other) {
      return this.event.equals(other.getEvent())
          && this.source.equals(other.getSource())
          && this.target.equals(other.getTarget());
    }
    return false;
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((source == null) ? 0 : source.hashCode());
    result = prime * result + ((target == null) ? 0 : target.hashCode());
    result = prime * result + ((event == null) ? 0 : event.hashCode());
    return result;
  }

  @Override
  public void verify() {
    if (type == TransitionType.INTERNAL && source != target) {
      throw new StateMachineException(String.format("Internal transition source state '%s' " +
          "and target state '%s' must be same.", source, target));
    }
  }
}
