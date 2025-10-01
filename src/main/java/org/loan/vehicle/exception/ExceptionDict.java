package org.loan.vehicle.exception;

public enum ExceptionDict {
    USER_INTERRUPT(new ProcessException("130", "Program interrupted by user")),
    UNKNOWN_ERROR(new ProcessException("999", "Program error")),

    INVALID_COMMAND(new ControllerException("C-001", "Invalid command")),
    INVALID_VALUE(new ControllerException("C-002", "Invalid input value format")),
    CONTROLLER_GLOBAL_ERROR(new ControllerException("C-999", "System unavailable"));


    public final BaseException e;

    ExceptionDict(BaseException e){
        this.e = e;
    }
}
