package com.lipalater.loan.app;

public interface CommandExecutor<C, R> {

  R execute(C cmd);

}
