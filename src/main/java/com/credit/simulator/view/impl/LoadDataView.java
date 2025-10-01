package com.credit.simulator.view.impl;

import com.credit.simulator.controller.IController;
import com.credit.simulator.controller.impl.LoadDataController;
import com.credit.simulator.model.ControllerResponse;
import com.credit.simulator.util.Commands;
import com.credit.simulator.view.ProcessView;

public class LoadDataView extends ProcessView {

    @Override
    protected IController initController() {
        return LoadDataController.getInstance();
    }

    @Override
    protected void showProcess() throws Exception {
        ControllerResponse response = controller.execute(Commands.LOAD);

        if (response.getStatusCode() != ControllerResponse.StatusCode.SUCCESS) {
            showResponseError(response);
        } else {
            inflateView(new CalculateView());
        }
    }
}
