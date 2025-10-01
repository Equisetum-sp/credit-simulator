package com.credit.simulator.view;

import com.credit.simulator.controller.IController;
import com.credit.simulator.exception.BaseException;
import com.credit.simulator.exception.ExceptionDict;
import com.credit.simulator.model.ControllerResponse;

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
