package com.lipalater.loan.domain.shared;

import lombok.RequiredArgsConstructor;

import java.io.Serializable;
import java.util.concurrent.ExecutionException;

@RequiredArgsConstructor
public class AggregateRoot<C extends Command, E extends Event, D extends Serializable> {

    private final CommandValidation<C> commandValidation;

    private final CommandHandler<C,E,D> commandHandler;


    public void execute(C command,D id) throws ExecutionException, InterruptedException {

    }



}
