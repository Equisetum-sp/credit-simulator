package org.loan.vehicle.controller;

import org.loan.vehicle.exception.ExceptionDict;
import org.loan.vehicle.model.ControllerResponse;
import org.loan.vehicle.model.VehicleLoan;

import static java.lang.String.format;

public interface IController {
    VehicleLoan sharedLoanData = new VehicleLoan();

    static ControllerResponse defaultUnknownPathResponse(String path){
        return new ControllerResponse(ControllerResponse.StatusCode.UNKNOWN_COMMAND, format("Unknown command '%s'", path), ExceptionDict.UNKNOWN_COMMAND.e);
    }

    ControllerResponse execute(String input);
}
