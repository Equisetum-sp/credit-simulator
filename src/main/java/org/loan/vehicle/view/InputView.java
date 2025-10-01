package org.loan.vehicle.view;

import org.loan.vehicle.controller.IController;

import java.util.Scanner;

public abstract class InputView extends BaseView {
    private final Scanner scanner;

    protected InputView(Scanner scanner) {
        super();
        this.scanner = scanner;
    }

    protected void showTitle(String title) {
        System.out.printf("=========== %s ===========%n", title);
    }

    protected String inputCommand() {
        System.out.print("Input command: ");
        String str = scanner.nextLine();
        return str != null ? str : "";
    }

    protected abstract void showContent();

    protected abstract void processInput(String input) throws Exception;

    @Override
    public void show() throws Exception {
        show(DEFAULT_TITLE);
    }

    public void show(String title) throws Exception {
        while (true) { //loop terminated through throwable from 'exit' command
            System.out.println("\f");
            showTitle(title);
            showContent();
            BaseView.showSeparator();
            processInput(inputCommand());
        }
    }
}
