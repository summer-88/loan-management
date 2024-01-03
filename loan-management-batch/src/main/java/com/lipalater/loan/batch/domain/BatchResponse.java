package com.lipalater.loan.batch.domain;

import java.util.Set;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;


@NoArgsConstructor
@Data
@Accessors(chain = true)
public class BatchResponse {

  private Long requestId;
  private Integer statusCode;
  private Set<Header> headers;
  private String body;
}
