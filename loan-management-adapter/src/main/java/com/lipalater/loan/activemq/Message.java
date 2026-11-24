package com.lipalater.loan.activemq;

import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import tools.jackson.databind.node.ObjectNode;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Message implements Serializable {

  @Serial
  private static final long serialVersionUID = -4230834259274268474L;

  private Long businessId;

  private String tag;

  private ObjectNode data;
}
