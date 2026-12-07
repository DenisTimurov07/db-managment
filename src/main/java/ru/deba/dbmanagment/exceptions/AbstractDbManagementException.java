package ru.deba.dbmanagment.exceptions;

public abstract class AbstractDbManagementException extends RuntimeException {
    public AbstractDbManagementException(String message) {
        super(message);
    }

    public AbstractDbManagementException(String message, Throwable cause) {
        super(message, cause);
    }
}
