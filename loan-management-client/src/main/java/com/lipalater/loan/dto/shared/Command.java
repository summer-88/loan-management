package com.lipalater.loan.dto.shared;

import java.io.Serial;
import java.io.Serializable;

/**
 * Command request from Client.
 *
 * @author Tony Xia
 *
 */
public abstract class Command implements Serializable {
    @Serial
    private static final long serialVersionUID = 5066160917047313490L;

    String transactionNo;

}
