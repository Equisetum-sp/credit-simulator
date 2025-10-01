package org.loan.vehicle;

import org.loan.vehicle.exception.ExceptionDict;
import org.loan.vehicle.exception.ProcessException;
import org.loan.vehicle.view.BaseView;
import org.loan.vehicle.view.impl.MainView;

import java.util.Scanner;

public class Main {
    private static void start(Scanner scanner) throws Exception{
        final BaseView INIT_VIEW = new MainView(scanner);

        INIT_VIEW.show();
    }

    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        Scanner scanner = new Scanner(System.in);
        String returnCode = ExceptionDict.UNKNOWN_ERROR.e.getCode();

        try {
            start(scanner);
        } catch (ProcessException e){
            System.out.printf("Process interrupted: %s%n", e.getMessage());
            returnCode = e.getCode();
        } catch (Exception e){
            System.out.println("!!! [FATAL] Runtime error occured !!!");
            e.printStackTrace(System.out);
            System.out.printf("Process interrupted: %s%n", ExceptionDict.UNKNOWN_ERROR.e.getMessage());
        }

        scanner.close();
        System.out.printf("Program terminated with code (%s) after running for %d ms", returnCode, System.currentTimeMillis() - startTime);
    }
}