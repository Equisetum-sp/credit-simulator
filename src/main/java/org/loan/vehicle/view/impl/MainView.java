package org.loan.vehicle.view.impl;

import org.loan.vehicle.controller.IController;
import org.loan.vehicle.controller.impl.InputDataController;
import org.loan.vehicle.exception.BaseException;
import org.loan.vehicle.exception.ExceptionDict;
import org.loan.vehicle.model.ControllerResponse;
import org.loan.vehicle.util.Commands;
import org.loan.vehicle.view.InputView;

import java.util.Scanner;

public class MainView extends InputView {
    public MainView(Scanner scanner) {
        super(scanner);
    }

    @Override
    public IController initController() {
        return InputDataController.getInstance();
    }

    @Override
    protected void showContent() {
        System.out.println("load existing (load)");
        System.out.println("show all command (show)");
        System.out.println("exit (exit)");
    }

    @Override
    protected void processInput(String rawInput) throws Exception {
        switch (rawInput.toLowerCase()) {
            case Commands.SHOW -> inflateView(new ShowCommandView());
            case Commands.LOAD -> inflateView(new LoadDataView());
            case Commands.CALCULATE -> inflateView(new CalculateView());
            case Commands.EXIT -> throw ExceptionDict.USER_INTERRUPT.e;
            default -> processControllerInput(rawInput);
        }
        System.out.println();
    }

    private void processControllerInput(String rawInput) {
        ControllerResponse response = controller.execute(rawInput);

        if (response.getStatusCode() == ControllerResponse.StatusCode.ERROR) {
            BaseException exception = response.getException() != null ? response.getException() : ExceptionDict.CONTROLLER_GLOBAL_ERROR.e;

            System.out.printf("Error (%s) occurred: %s%n", exception.getCode(), exception.getMessage());
            System.out.printf("Message: %s%n", response.getOutput());
        }
        else {
            System.out.println(response.getOutput());
        }
    }
}
