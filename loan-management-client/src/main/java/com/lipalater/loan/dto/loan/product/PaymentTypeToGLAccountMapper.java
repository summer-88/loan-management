package com.lipalater.loan.dto.loan.product;

import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentTypeToGLAccountMapper implements Serializable {

  @Serial
  private static final long serialVersionUID = -4724362238942310007L;
  private PaymentType paymentType;
  private GLAccount fundSourceAccount;

  @Getter
  @Setter
  public static class PaymentType implements Serializable {

    @Serial
    private static final long serialVersionUID = 5358410993827189359L;
    private Long id;
    private String name;
    private boolean deleted;
  }

  @Getter
  @Setter
  public static class GLAccount implements Serializable {

    @Serial
    private static final long serialVersionUID = -344168224239062898L;
    private Long id;
    private String name;
    private String glCode;
  }

}
