package org.loan.vehicle.controller.impl;

import org.loan.vehicle.controller.IController;
import org.loan.vehicle.model.ControllerResponse;

public class LoadDataController implements IController {
    private static IController INSTANCE = null;

    private LoadDataController() {}

    public static IController getInstance() {
        if (INSTANCE == null){
            INSTANCE = new LoadDataController();
        }

        return INSTANCE;
    }

    public ControllerResponse loadData(){
        return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, "");
    }

    @Override
    public ControllerResponse execute(String input) {
        return loadData();
    }
}
