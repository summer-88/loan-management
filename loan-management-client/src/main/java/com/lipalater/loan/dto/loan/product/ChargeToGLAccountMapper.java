package com.lipalater.loan.dto.loan.product;

import com.lipalater.loan.dto.loan.product.PaymentTypeToGLAccountMapper.GLAccount;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChargeToGLAccountMapper implements Serializable {

  @Serial
  private static final long serialVersionUID = -2382191322561713032L;

  private Charge charge;

  private GLAccount incomeAccount;

  @Getter
  @Setter
  public static class Charge implements Serializable {

    @Serial
    private static final long serialVersionUID = 5358410993827189359L;
    private Long id;
    private String name;
    private boolean active;
    private boolean penalty;
    private boolean allowOverride;
  }

}
