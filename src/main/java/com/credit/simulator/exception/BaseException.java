package com.credit.simulator.exception;

public abstract class BaseException extends Exception{
    private final String code;

    protected BaseException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
