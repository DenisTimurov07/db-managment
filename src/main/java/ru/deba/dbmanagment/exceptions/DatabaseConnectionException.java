package ru.deba.dbmanagment.exceptions;

public class DatabaseConnectionException extends AbstractDbManagementException {
    public DatabaseConnectionException(String message) {
        super(message);
    }

    public DatabaseConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}
