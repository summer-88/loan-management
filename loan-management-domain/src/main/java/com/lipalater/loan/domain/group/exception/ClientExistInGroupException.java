package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class ClientExistInGroupException extends BaseException {

    public ClientExistInGroupException(final Long clientId, final Long groupId) {
        super("error.msg.group.client.exist.in.group",
                "Client with identifier " + clientId + " is already exists in Group with identifier " + groupId);
    }

}
