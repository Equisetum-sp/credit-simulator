package org.loan.vehicle.view;

import org.loan.vehicle.controller.IController;
import org.loan.vehicle.exception.BaseException;
import org.loan.vehicle.exception.ExceptionDict;
import org.loan.vehicle.model.ControllerResponse;

public abstract class BaseView {
    protected static final String DEFAULT_TITLE = "Credit Simulator";

    protected final IController controller;

    protected BaseView() {
        controller = initController();
    }

    protected static void showSeparator() {
        System.out.printf("--------------------------%n");
    }

    protected void inflateView(BaseView view) {
        try {
            view.show();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected void showResponseError(ControllerResponse response) {
        BaseException exception = response.getException() != null ? response.getException() : ExceptionDict.CONTROLLER_GLOBAL_ERROR.e;

        System.out.printf("Error (%s) occurred: %s%n", exception.getCode(), exception.getMessage());
        System.out.printf("Message: %s%n", response.getOutput());
    }

    protected abstract IController initController();

    public abstract void show() throws Exception;
}
