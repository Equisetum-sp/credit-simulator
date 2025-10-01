package org.loan.vehicle.view;

public interface IView {
    static final String DEFAULT_TITLE = "Credit Simulator";

    static void showSeparator(){
        System.out.printf("--------------------------%n");
    }

    void show() throws Exception;
}
