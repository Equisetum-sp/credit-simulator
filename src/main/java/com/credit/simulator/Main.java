package com.credit.simulator;

import com.credit.simulator.exception.ExceptionDict;
import com.credit.simulator.exception.ProcessException;
import com.credit.simulator.view.BaseView;
import com.credit.simulator.view.impl.MainView;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    private static void start(Scanner inputScanner, Scanner fileScanner) throws Exception {
        final BaseView INIT_VIEW = fileScanner == null ? new MainView(inputScanner) : new MainView(inputScanner, fileScanner);

        INIT_VIEW.show();
    }

    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        Scanner fileScanner = null;
        if (args.length > 0) {
            try {
                String filePath = args[0];
                String fileContent = Files.readString(Paths.get(filePath));
                if (!fileContent.endsWith("\n"))
                    fileContent = fileContent + "\n";

                ByteArrayInputStream inputStream = new ByteArrayInputStream(fileContent.getBytes(StandardCharsets.UTF_8));
                fileScanner = new Scanner(inputStream);
            } catch (Exception e) {
                System.out.printf("Failed to read file '%s': %s%n", args[0], e.getMessage());
            }
        }

        Scanner inputScanner = new Scanner(System.in);

        String returnCode = ExceptionDict.UNKNOWN_ERROR.e.getCode();

        try {
            start(inputScanner, fileScanner);
        } catch (ProcessException e) {
            System.out.printf("Process interrupted: %s%n", e.getMessage());
            returnCode = e.getCode();
        } catch (Exception e) {
            System.out.println("!!! [FATAL] Runtime error occured !!!");
            e.printStackTrace(System.out);
            System.out.printf("Process interrupted: %s%n", ExceptionDict.UNKNOWN_ERROR.e.getMessage());
        }

        inputScanner.close();
        if (fileScanner != null) fileScanner.close();
        System.out.printf("Program terminated with code (%s) after running for %d ms%n", returnCode, System.currentTimeMillis() - startTime);
    }
}