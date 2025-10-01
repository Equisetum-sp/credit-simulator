package com.credit.simulator.model;

import com.credit.simulator.exception.BaseException;
import com.credit.simulator.exception.ExceptionDict;

public class ControllerResponse {
    public enum StatusCode {
        SUCCESS,
        UNKNOWN_COMMAND,
        TIMEOUT,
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
        this(statusCode, output, ExceptionDict.CONTROLLER_GLOBAL_ERROR.e);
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
