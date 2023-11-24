package com.lipalater.loan.app.statemachine;

/**
 * StateContext
 *
 * @author Tony Xia
 */
public interface StateContext<S, E, C> {

  /**
   * Gets the transition.
   *
   * @return the transition
   */
  Transition<S, E, C> getTransition();

  /**
   * Gets the state machine.
   *
   * @return the state machine
   */
  StateMachine<S, E, C> getStateMachine();
}
