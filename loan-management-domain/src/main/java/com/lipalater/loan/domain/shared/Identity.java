package com.lipalater.loan.domain.shared;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.io.Serial;
import java.util.UUID;

public abstract class Identity implements ValueObject<Identity> {
    @Serial
    private static final long serialVersionUID = -5954816339230999965L;
    @NotNull
    @Size(min = 16, max = 50)
    public final String id;

    protected Identity() {
        this.id = String.format(getPrefix(), UUID.randomUUID().toString());
    }

    protected Identity(String id) {
        this.id = id;
    }

    @Override
    public boolean sameValueAs(Identity other) {
        return other != null && this.id.equals(other.id);
    }

    protected abstract String getPrefix();
}
