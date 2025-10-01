package org.loan.vehicle.controller.impl;

import org.loan.vehicle.controller.IController;
import org.loan.vehicle.util.Commands;
import org.loan.vehicle.model.ControllerResponse;

public class CalculateDataController implements IController {
    private static IController INSTANCE = null;

    private CalculateDataController() {}

    public static IController getInstance() {
        if (INSTANCE == null){
            INSTANCE = new CalculateDataController();
        }

        return INSTANCE;
    }

    @Override
    public ControllerResponse execute(String input) {
        return pathMapping(input);
    }

    private ControllerResponse pathMapping(String path) {
        return switch (path) {
            case Commands.INQUIRY -> inquiryCurrentLoanData();
            case Commands.CALCULATE -> calculateCurrentLoanData();
            default -> IController.defaultUnknownPathResponse(path);
        };
    }

    private ControllerResponse inquiryCurrentLoanData() {
        return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, sharedLoanData.toString());
    }

    private ControllerResponse calculateCurrentLoanData() {
        if (sharedLoanData.isValid()){
            //start calculation
        }
        return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, sharedLoanData.toString());
    }
}
