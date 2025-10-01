package com.credit.simulator.view.impl;

import com.credit.simulator.controller.IController;
import com.credit.simulator.controller.impl.InputDataController;
import com.credit.simulator.exception.ExceptionDict;
import com.credit.simulator.model.ControllerResponse;
import com.credit.simulator.util.Commands;
import com.credit.simulator.view.InputView;

import java.util.Scanner;

import static java.lang.String.format;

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
        String commandFormat = "%s\t\t%s%n";

        showSeparator();
        System.out.printf("%s\t%s%n", "Commands", "Description");
        showSeparator();

        System.out.printf(commandFormat, Commands.LOAD, format("Load existing data from API. Upon success, automatically execute '%s' command", Commands.CALCULATE));
        System.out.printf("%s\t%s%n", Commands.CALCULATE, "Show current loan data and calculation result");
        System.out.printf(commandFormat, Commands.SHOW, "Show all available commands");
        System.out.printf(commandFormat, Commands.EXIT, "Exit and end program");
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
