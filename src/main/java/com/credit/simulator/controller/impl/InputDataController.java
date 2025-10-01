package com.credit.simulator.controller.impl;

import com.credit.simulator.controller.IController;
import com.credit.simulator.exception.ExceptionDict;
import com.credit.simulator.model.ControllerResponse;
import com.credit.simulator.model.VehicleLoan;
import com.credit.simulator.util.Commands;
import com.credit.simulator.util.Constants;

import java.time.Year;

import static java.lang.String.format;

public class InputDataController implements IController {
    private static IController INSTANCE = null;

    private InputDataController() {
    }

    public static IController getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new InputDataController();
        }

        return INSTANCE;
    }

    @Override
    public ControllerResponse execute(String input) {
        String[] extractedInput = input.split(" ");
        if (extractedInput.length != 2) {
            return new ControllerResponse(ControllerResponse.StatusCode.UNKNOWN_COMMAND, format("Invalid command '%s'", input), ExceptionDict.INVALID_COMMAND_SYNTAX.e);
        }

        String path = extractedInput[0].toLowerCase();
        String inputVal = extractedInput[1].toLowerCase();

        ControllerResponse response;

        try {
            response = pathMapping(path, inputVal);
        } catch (Exception e) {
            response = new ControllerResponse(ControllerResponse.StatusCode.ERROR, e.getMessage(), ExceptionDict.CONTROLLER_GLOBAL_ERROR.e);
        }

        return response;
    }

    private ControllerResponse pathMapping(String path, String inputVal) {
        return switch (path) {
            case Commands.TYPE -> inputVehicleType(inputVal);
            case Commands.STATUS -> inputVehicleStatus(inputVal);
            case Commands.YEAR -> inputVehicleYear(inputVal);
            case Commands.AMOUNT -> inputVehicleLoanAmount(inputVal);
            case Commands.TENOR -> inputVehicleTenor(inputVal);
            case Commands.DP -> inputVehicleLoanDp(inputVal);
            default -> IController.defaultUnknownPathResponse(path);
        };
    }

    public ControllerResponse inputVehicleType(String inputVal) {
        for (VehicleLoan.Type type : VehicleLoan.Type.values()) {
            if (type.label.equalsIgnoreCase(inputVal)) {
                sharedLoanData.setType(type);
                return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, "Set loan vehicle type as " + type.label);
            }
        }

        return new ControllerResponse(ControllerResponse.StatusCode.ERROR, "Vehicle type not found", ExceptionDict.INVALID_VALUE.e);
    }

    public ControllerResponse inputVehicleStatus(String inputVal) {
        for (VehicleLoan.Status status : VehicleLoan.Status.values()) {
            if (status.label.equalsIgnoreCase(inputVal)) {
                sharedLoanData.setStatus(status);
                return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, "Set loan vehicle status as " + status.label);
            }
        }

        return new ControllerResponse(ControllerResponse.StatusCode.ERROR, "Vehicle status not found", ExceptionDict.INVALID_VALUE.e);
    }

    public ControllerResponse inputVehicleYear(String inputVal) {
        int year = 0;
        try {
            year = Integer.parseInt(inputVal);
            if (year < 1000 || year > 9999) {
                throw new NumberFormatException("Loan year must be 4 digits");
            }

            if (sharedLoanData.getStatus() == null) {
                throw new Exception("Vehicle status must be input first");
            }

            if (sharedLoanData.getStatus() == VehicleLoan.Status.BARU && year < (Year.now().getValue() - 1)) {
                throw new Exception(format("New vehicle year cannot be lower than %d", Year.now().getValue() - 1));
            }

            sharedLoanData.setYear(year);

            return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, "Set loan vehicle year as " + year);

        } catch (Exception e) {
            return new ControllerResponse(ControllerResponse.StatusCode.ERROR, e.getMessage(), ExceptionDict.INVALID_VALUE.e);
        }
    }

    public ControllerResponse inputVehicleLoanAmount(String inputVal) {
        long amount = 0;
        try {
            amount = Long.parseLong(inputVal);

            if (amount < 1 || amount > Constants.MAX_LOAN_AMOUNT) {
                throw new NumberFormatException("Invalid loan amount");
            }

            sharedLoanData.setLoanAmount(amount);

            return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, "Set loan amount as " + amount);

        } catch (Exception e) {
            return new ControllerResponse(ControllerResponse.StatusCode.ERROR, e.getMessage(), ExceptionDict.INVALID_VALUE.e);
        }
    }

    public ControllerResponse inputVehicleTenor(String inputVal) {
        int tenor = 0;
        try {
            tenor = Integer.parseInt(inputVal);

            if (tenor < 1 || tenor > 6) {
                throw new NumberFormatException("Tenor must be between 1 to 6 years");
            }

            sharedLoanData.setTenor(tenor);

            return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, "Set loan tenor as " + tenor);

        } catch (Exception e) {
            return new ControllerResponse(ControllerResponse.StatusCode.ERROR, e.getMessage(), ExceptionDict.INVALID_VALUE.e);
        }
    }

    public ControllerResponse inputVehicleLoanDp(String inputVal) {
        long dp = 0;
        try {
            dp = Long.parseLong(inputVal);

            if (sharedLoanData.getStatus() == null) {
                throw new Exception("Vehicle status must be input first");
            }

            if (sharedLoanData.getLoanAmount() < 1) {
                throw new Exception("Vehicle loan amount must be input first");
            }

            if (dp < (sharedLoanData.getStatus().dpRate * sharedLoanData.getLoanAmount() / 100)) {
                throw new Exception(format("Loan dp must be equal or greater than %d%% loan amount", sharedLoanData.getStatus().dpRate * sharedLoanData.getLoanAmount() / 100));
            }

            sharedLoanData.setDp(dp);

            return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, "Set loan dp as " + dp);

        } catch (Exception e) {
            return new ControllerResponse(ControllerResponse.StatusCode.ERROR, e.getMessage(), ExceptionDict.INVALID_VALUE.e);
        }
    }
}
