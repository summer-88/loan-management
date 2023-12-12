package com.lipalater.loan.dto.shared;

import java.io.Serial;
import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Command request from Client.
 *
 * @author Tony Xia
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public abstract class Command implements Serializable {

  @Serial
  private static final long serialVersionUID = 5066160917047313490L;

  String transactionNo;

}
