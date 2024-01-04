package com.lipalater.loan.batch.exception;

public class TaskException extends RuntimeException {
    public TaskException(Exception e) {
        super(e);
    }
}
