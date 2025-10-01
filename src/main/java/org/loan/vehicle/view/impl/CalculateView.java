package org.loan.vehicle.view.impl;

import org.loan.vehicle.controller.IController;
import org.loan.vehicle.controller.impl.CalculateDataController;
import org.loan.vehicle.model.ControllerResponse;
import org.loan.vehicle.util.Commands;
import org.loan.vehicle.view.ProcessView;

public class CalculateView extends ProcessView {

    @Override
    protected void showProcess() throws Exception {
        showSubtitle("Current data");
        ControllerResponse inquiryResponse = controller.execute(Commands.INQUIRY);
        System.out.println(inquiryResponse.getOutput());

        ControllerResponse calculateResponse = controller.execute(Commands.CALCULATE);
        if (calculateResponse.getStatusCode() != ControllerResponse.StatusCode.SUCCESS) {
            showResponseError(calculateResponse);
        } else {
            System.out.println(calculateResponse.getOutput());
        }
    }

    @Override
    protected IController initController() {
        return CalculateDataController.getInstance();
    }
}
