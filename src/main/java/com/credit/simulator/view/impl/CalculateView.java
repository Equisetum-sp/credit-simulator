package com.credit.simulator.view.impl;

import com.credit.simulator.controller.IController;
import com.credit.simulator.controller.impl.CalculateDataController;
import com.credit.simulator.model.ControllerResponse;
import com.credit.simulator.util.Commands;
import com.credit.simulator.view.ProcessView;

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
