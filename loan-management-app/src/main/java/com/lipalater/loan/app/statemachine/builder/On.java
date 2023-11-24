package com.lipalater.loan.app.statemachine.builder;


import com.lipalater.loan.app.statemachine.Condition;

/**
 * On
 */
public interface On<S, E, C> extends When<S, E, C> {

  /**
   * Add condition for the transition
   *
   * @param condition transition condition
   * @return When clause builder
   */
  When<S, E, C> when(Condition<C> condition);
}
