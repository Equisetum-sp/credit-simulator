package org.loan.vehicle.view.impl;

import org.loan.vehicle.controller.IController;
import org.loan.vehicle.controller.impl.LoadDataController;
import org.loan.vehicle.model.ControllerResponse;
import org.loan.vehicle.util.Commands;
import org.loan.vehicle.view.ProcessView;

public class LoadDataView extends ProcessView {

    @Override
    protected IController initController() {
        return LoadDataController.getInstance();
    }

    @Override
    protected void showProcess() throws Exception {
        ControllerResponse response = controller.execute(Commands.LOAD);
        System.out.println("Controller response: " + response.getOutput());
        if (response.getStatusCode() == ControllerResponse.StatusCode.SUCCESS){
            inflateView(new CalculateView());
        }
    }
}
