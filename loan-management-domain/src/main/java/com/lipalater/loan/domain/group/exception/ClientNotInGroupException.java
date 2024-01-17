package com.lipalater.loan.domain.group.exception;

import com.lipalater.loan.domain.exception.BaseException;

public class ClientNotInGroupException extends BaseException {

    public ClientNotInGroupException(final Long clientId, final Long groupId) {
        this("group.client.not.in.group", "Client with identifier " + clientId + " is not in Group with identifier " + groupId, clientId,
                groupId);

    }

    public ClientNotInGroupException(final String postFix, final String defaultUserMessage, final Object... defaultUserMessageArgs) {
        super("error.msg." + postFix, defaultUserMessage);
    }

}
