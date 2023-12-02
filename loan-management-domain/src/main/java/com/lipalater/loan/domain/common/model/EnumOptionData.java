package com.lipalater.loan.domain.common.model;

import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * <p>
 * Immutable data object representing generic enumeration value.
 * </p>
 */
@Getter
@EqualsAndHashCode
@AllArgsConstructor
public class EnumOptionData implements Serializable {

    @Serial
    private static final long serialVersionUID = -2849266996040794123L;
    private final Long id;
    private final String code;
    private final String value;
}
