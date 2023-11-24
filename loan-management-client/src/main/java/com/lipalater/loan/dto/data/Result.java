package com.lipalater.loan.dto.data;

import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Result implements Serializable {

  @Serial
  private static final long serialVersionUID = 7261164167390706052L;

  private Integer resourceId;
}
