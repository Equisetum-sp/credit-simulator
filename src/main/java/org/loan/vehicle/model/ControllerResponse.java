package org.loan.vehicle.model;

import org.loan.vehicle.exception.BaseException;

public class ControllerResponse {
    public enum StatusCode {
        SUCCESS,
        ERROR
    }

    private final StatusCode statusCode;
    private final String output;
    private final BaseException exception;

    public ControllerResponse(StatusCode statusCode, String output, BaseException exception) {
        this.statusCode = statusCode;
        this.output = output;
        this.exception = exception;
    }

    public ControllerResponse(StatusCode statusCode, String output) {
        this(statusCode, output, null);
    }

    public StatusCode getStatusCode() {
        return statusCode;
    }

    public String getOutput() {
        return output;
    }

    public BaseException getException() {
        return exception;
    }
}
