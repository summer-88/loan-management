package com.lipalater.loan.app.statemachine.builder;

/**
 * ExternalTransitionsBuilder This builder is for multiple transitions, currently only support
 * multiple sources <----> one target
 */
public interface ExternalTransitionsBuilder<S, E, C> {

  /**
   * 变长参数只用于遍历，不会被当作数组保存或暴露，因此不存在堆污染风险。
   */
  @SuppressWarnings("unchecked")
  From<S, E, C> fromAmong(S... stateIds);
}
