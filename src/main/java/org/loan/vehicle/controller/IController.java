package org.loan.vehicle.controller;

import org.loan.vehicle.model.ControllerResponse;
import org.loan.vehicle.model.VehicleLoan;

public interface IController {
    VehicleLoan sharedLoanData = new VehicleLoan();

    ControllerResponse execute(String input);
}
