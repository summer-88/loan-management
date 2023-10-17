package com.lipalater.loan.domain.shared;

import java.io.Serializable;
import java.util.concurrent.CompletableFuture;

public interface CommandHandler<C extends Command, E extends Event, D extends Serializable> {
    CompletableFuture<E> handle(C command, D entityId);

}
