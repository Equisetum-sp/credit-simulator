package org.loan.vehicle.controller.impl;

import org.loan.vehicle.controller.IController;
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
        return null;
    }
}
