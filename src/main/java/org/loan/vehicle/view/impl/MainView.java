package org.loan.vehicle.view.impl;

import org.loan.vehicle.controller.IController;
import org.loan.vehicle.controller.impl.InputDataController;
import org.loan.vehicle.controller.impl.LoadDataController;
import org.loan.vehicle.exception.ExceptionDict;
import org.loan.vehicle.model.ControllerResponse;
import org.loan.vehicle.util.Commands;
import org.loan.vehicle.view.InputView;

import java.util.Map;
import java.util.Scanner;

public class MainView extends InputView {
    public MainView(Scanner scanner) {
        super(scanner);
    }

    @Override
    protected Map<String, IController> initControllerMap() {
        return Map.of(
                Commands.LOAD, LoadDataController.getInstance(),
                
                Commands.TYPE, InputDataController.getInstance(),
                Commands.STATUS, InputDataController.getInstance(),
                Commands.YEAR, InputDataController.getInstance(),
                Commands.AMOUNT, InputDataController.getInstance(),
                Commands.TENOR, InputDataController.getInstance(),
                Commands.DP, InputDataController.getInstance()
        );
    }

    @Override
    protected void showContent() {
        System.out.println("load existing (load)");
        System.out.println("show command (show)");
        System.out.println("exit (exit)");
    }

    @Override
    protected void processInput(String rawInput) throws Exception {
        String command = rawInput.split(" ")[0].toLowerCase();
        
        if (controllerMap.containsKey(command)){
            processControllerInput(controllerMap.get(command), rawInput);
        }
        else {
            processSystemInput(rawInput);
        }
    }

    private void processControllerInput(IController controller, String input) {
        ControllerResponse response = controller.execute(input);

        if (response.getStatusCode() == ControllerResponse.StatusCode.SUCCESS){
            System.out.println(response.getOutput());
        }
        else {
            System.out.printf("Error (%s) occured: %s%n", response.getException().getCode(), response.getException().getMessage());
            System.out.printf("Message: %s%n", response.getOutput());
        }
    }

    private void processSystemInput(String rawInput) throws Exception{
        switch (rawInput.toLowerCase()) {
            case "show": {
                showCommands();
                break;
            }

            case "exit": {
                throw ExceptionDict.USER_INTERRUPT.e;
            }

            default: {
                System.out.printf("Unknown command '%s'%n", rawInput);
                break;
            }
        }
    }

    private void showCommands() {
        try {
            new ShowCommandView().show();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
