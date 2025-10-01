package org.loan.vehicle.view;

import org.loan.vehicle.controller.IController;

public abstract class BaseView {
    protected static final String DEFAULT_TITLE = "Credit Simulator";

    protected final IController controller;

    protected BaseView() {
        controller = initController();
    }

    protected static void showSeparator(){
        System.out.printf("--------------------------%n");
    }

    protected void inflateView(BaseView view) {
        try {
            view.show();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected abstract IController initController();

    public abstract void show() throws Exception;
}
