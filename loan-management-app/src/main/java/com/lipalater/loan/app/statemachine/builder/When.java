package com.lipalater.loan.app.statemachine.builder;


import com.lipalater.loan.app.statemachine.Action;

/**
 * When
 */
public interface When<S, E, C> {

  /**
   * Define action to be performed during transition
   *
   * @param action performed action
   */
  void perform(Action<S, E, C> action);
}
