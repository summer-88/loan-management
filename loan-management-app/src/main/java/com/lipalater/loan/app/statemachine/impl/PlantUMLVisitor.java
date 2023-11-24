package com.lipalater.loan.app.statemachine.impl;


import com.lipalater.loan.app.statemachine.State;
import com.lipalater.loan.app.statemachine.StateMachine;
import com.lipalater.loan.app.statemachine.Transition;
import com.lipalater.loan.app.statemachine.Visitor;

/**
 * PlantUMLVisitor
 */
public class PlantUMLVisitor implements Visitor {

  /**
   * Since the state machine is stateless, there is no initial state.
   * <p>
   * You have to add "[*] -> initialState" to mark it as a state machine diagram. otherwise it will
   * be recognized as a sequence diagram.
   *
   * @param visitable the element to be visited.
   * @return
   */
  @Override
  public String visitOnEntry(StateMachine<?, ?, ?> visitable) {
    return "@startuml" + LF;
  }

  @Override
  public String visitOnExit(StateMachine<?, ?, ?> visitable) {
    return "@enduml";
  }

  @Override
  public String visitOnEntry(State<?, ?, ?> state) {
    StringBuilder sb = new StringBuilder();
    for (Transition transition : state.getAllTransitions()) {
      sb.append(transition.getSource().getId())
          .append(" --> ")
          .append(transition.getTarget().getId())
          .append(" : ")
          .append(transition.getEvent())
          .append(LF);
    }
    return sb.toString();
  }

  @Override
  public String visitOnExit(State<?, ?, ?> state) {
    return "";
  }
}
