package com.credit.simulator.view;

import java.util.Scanner;

public abstract class InputView extends BaseView {
    private final Scanner scanner;
    private Scanner fileScanner = null;

    protected InputView(Scanner scanner) {
        super();
        this.scanner = scanner;
    }

    protected InputView(Scanner inputScanner, Scanner fileScanner) {
        this(inputScanner);
        this.fileScanner = fileScanner;
    }

    protected void showTitle(String title) {
        System.out.printf("=========== %s ===========%n", title);
    }

    protected String inputCommand() {
        System.out.print("Input command: ");

        String str = "";
        if (fileScanner != null && fileScanner.hasNextLine()){
            str = fileScanner.nextLine();
            System.out.println(str);
        }
        else {
            str = scanner.nextLine();
        }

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
