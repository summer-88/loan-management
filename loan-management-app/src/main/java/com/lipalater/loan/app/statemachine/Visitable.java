package com.lipalater.loan.app.statemachine;

/**
 * Visitable
 *
 * @author Tony Xia
 */
public interface Visitable {

  String accept(final Visitor visitor);
}
