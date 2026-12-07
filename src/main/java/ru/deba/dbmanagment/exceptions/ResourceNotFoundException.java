package ru.deba.dbmanagment.exceptions;

public class ResourceNotFoundException extends AbstractDbManagementException {
    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
