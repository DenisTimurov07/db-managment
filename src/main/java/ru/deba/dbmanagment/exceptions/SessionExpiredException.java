package ru.deba.dbmanagment.exceptions;

public class SessionExpiredException extends AbstractDbManagementException {
    public SessionExpiredException(String message) {
        super(message);
    }

    public SessionExpiredException(String message, Throwable cause) {
        super(message, cause);
    }
}
