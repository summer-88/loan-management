package com.lipalater.loan.domain.shared;

import lombok.AllArgsConstructor;

import java.util.Set;

@AllArgsConstructor
public class CommandFailure {
    public final Set<String> codes;
}
