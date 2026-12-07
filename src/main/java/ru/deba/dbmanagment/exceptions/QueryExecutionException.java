package ru.deba.dbmanagment.exceptions;

public class QueryExecutionException extends AbstractDbManagementException {
    public QueryExecutionException(String message) {
        super(message);
    }

    public QueryExecutionException(String message, Throwable cause) {
        super(message, cause);
    }
}
