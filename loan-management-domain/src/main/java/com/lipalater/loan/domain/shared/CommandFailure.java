package com.lipalater.loan.domain.shared;

import java.util.Set;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CommandFailure {

  public final Set<String> codes;
}
