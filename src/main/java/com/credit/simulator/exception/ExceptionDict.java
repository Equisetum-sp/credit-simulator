package com.credit.simulator.exception;

public enum ExceptionDict {
    USER_INTERRUPT(new ProcessException("130", "Program interrupted by user")),
    UNKNOWN_ERROR(new ProcessException("999", "Program error")),

    INVALID_COMMAND_SYNTAX(new ControllerException("C-001", "Invalid command syntax")),
    INVALID_VALUE(new ControllerException("C-002", "Invalid input value")),
    CALCULATION_ERROR(new ControllerException("C-101", "Unable to calculate loan")),
    WS_TIMEOUT(new ControllerException("C-501", "Request to web service timeout")),
    WS_GLOBAL_ERROR(new ControllerException("C-599", "Web service unavailable")),
    UNKNOWN_COMMAND(new ControllerException("C-900", "Unknown command")),
    CONTROLLER_GLOBAL_ERROR(new ControllerException("C-999", "System unavailable"));


    public final BaseException e;

    ExceptionDict(BaseException e) {
        this.e = e;
    }
}
