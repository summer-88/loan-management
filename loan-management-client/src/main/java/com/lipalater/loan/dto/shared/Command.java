package com.lipalater.loan.dto.shared;

import java.io.Serial;

/**
 * Command request from Client.
 *
 * @author Tony Xia
 *
 */
public abstract class Command extends DTO {
    @Serial
    private static final long serialVersionUID = 5066160917047313490L;

    String transactionNo;

}
