package com.credit.simulator.controller;

import com.credit.simulator.exception.ExceptionDict;
import com.credit.simulator.model.ControllerResponse;
import com.credit.simulator.model.VehicleLoan;

import static java.lang.String.format;

public interface IController {
    VehicleLoan sharedLoanData = new VehicleLoan();

    static ControllerResponse defaultUnknownPathResponse(String path){
        return new ControllerResponse(ControllerResponse.StatusCode.UNKNOWN_COMMAND, format("Unknown command '%s'", path), ExceptionDict.UNKNOWN_COMMAND.e);
    }

    ControllerResponse execute(String input);
}
