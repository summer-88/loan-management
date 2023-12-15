package com.lipalater.loan.dto.shared;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class CommonDeleteCommand extends Command {

  private Long id;
}
