package com.lipalater.loan.dto.shared;

import java.io.Serial;

/**
 * Command request from Client.
 *
 * @author Frank Zhang 2020.11.13
 *
 */
public abstract class Command extends DTO {
    @Serial
    private static final long serialVersionUID = 5066160917047313490L;

    String transactionNo;


    public abstract void getExecutor();
}
