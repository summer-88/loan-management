package com.lipalater.loan.activemq;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Message implements Serializable {

  @Serial
  private static final long serialVersionUID = -4230834259274268474L;

  private Integer businessId;

  private String tag;

  private ObjectNode data;
}
