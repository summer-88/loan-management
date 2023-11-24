package com.lipalater.loan.app.statemachine.builder;

/**
 * InternalTransitionBuilder
 */
public interface InternalTransitionBuilder<S, E, C> {

  /**
   * Build an internal transition
   *
   * @param stateId id of transition
   * @return To clause builder
   */
  To<S, E, C> within(S stateId);
}
