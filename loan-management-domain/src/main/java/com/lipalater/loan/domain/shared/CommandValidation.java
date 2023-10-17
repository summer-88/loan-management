package com.lipalater.loan.domain.shared;

import java.util.concurrent.CompletableFuture;

public interface CommandValidation<C extends Command> {

    CompletableFuture<C> acceptOrReject(C command);

}
