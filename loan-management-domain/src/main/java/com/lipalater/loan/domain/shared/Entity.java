package com.lipalater.loan.domain.shared;

import java.io.Serializable;

/**
 * An entity, as explained in the DDD book.
 */
public interface Entity<T extends Entity<T, D>, D extends Serializable> {

    /**
     * Entities compare by identity, not by attributes.
     *
     * @param other The other entity.
     * @return true if the identities are the same, regardless of other attributes.
     */
    default boolean sameIdentityAs(T other) {
        return other != null && this.id().equals(other.id());
    }

    D id();
}
