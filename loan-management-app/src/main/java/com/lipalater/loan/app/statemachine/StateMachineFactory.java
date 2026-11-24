package com.lipalater.loan.app.statemachine;

import com.lipalater.loan.app.statemachine.exception.StateMachineException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * StateMachineFactory
 *
 * @author Tony Xia
 */
public class StateMachineFactory {

  static final Map<String /* machineId */, StateMachine<?, ?, ?>> stateMachineMap = new ConcurrentHashMap<>();

  public static <S, E, C> void register(StateMachine<S, E, C> stateMachine) {
    String machineId = stateMachine.getMachineId();
    if (stateMachineMap.get(machineId) != null) {
      throw new StateMachineException(
          "The state machine with id [" + machineId + "] is already built, no need to build again");
    }
    stateMachineMap.put(stateMachine.getMachineId(), stateMachine);
  }

  /**
   * 状态机以 machineId 为键注册，泛型参数在运行时已擦除，类型匹配由调用方保证。
   */
  @SuppressWarnings("unchecked")
  public static <S, E, C> StateMachine<S, E, C> get(String machineId) {
    StateMachine<?, ?, ?> stateMachine = stateMachineMap.get(machineId);
    if (stateMachine == null) {
      throw new StateMachineException(
          "There is no stateMachine instance for " + machineId + ", please build it first");
    }
    return (StateMachine<S, E, C>) stateMachine;
  }
}
