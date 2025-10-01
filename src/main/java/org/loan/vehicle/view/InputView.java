package org.loan.vehicle.view;

import org.loan.vehicle.controller.IController;

import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;

public abstract class InputView implements IView {
    private final Scanner scanner;

    protected final Map<String, IController> controllerMap;

    protected InputView(Scanner scanner) {
        this.scanner = scanner;
        controllerMap = initControllerMap();
    }

    protected abstract Map<String, IController> initControllerMap();

    protected void showTitle(String title){
        System.out.printf("=========== %s ===========%n", title);
    }

    protected void showTitle(){
        showTitle(DEFAULT_TITLE);
    }

    protected abstract void showContent();

    protected String inputCommand(){
        System.out.print("Input command: ");
        String str = scanner.nextLine();
        return str != null ? str : "";
    }

    protected abstract void processInput(String input) throws Exception;

    @Override
    public void show() throws Exception {
        show(DEFAULT_TITLE);
    }

    public void show(String title) throws Exception {
        while (true){ //loop terminated through throwable from 'exit' command
            System.out.println("\f");
            showTitle(title);
            showContent();
            IView.showSeparator();
            processInput(inputCommand());
        }
    }
}
