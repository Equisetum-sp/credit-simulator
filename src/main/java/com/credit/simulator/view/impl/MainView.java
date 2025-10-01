package com.credit.simulator.view.impl;

import com.credit.simulator.controller.IController;
import com.credit.simulator.controller.impl.InputDataController;
import com.credit.simulator.exception.ExceptionDict;
import com.credit.simulator.model.ControllerResponse;
import com.credit.simulator.util.Commands;
import com.credit.simulator.view.InputView;

import java.util.Scanner;

public class MainView extends InputView {
    public MainView(Scanner scanner) {
        super(scanner);
    }

    public MainView(Scanner inputScanner, Scanner fileScanner) {
        super(inputScanner,fileScanner);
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
            showResponseError(response);
        } else {
            System.out.println(response.getOutput());
        }
    }
}
