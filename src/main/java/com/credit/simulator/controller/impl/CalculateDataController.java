package com.credit.simulator.controller.impl;

import com.credit.simulator.controller.IController;
import com.credit.simulator.exception.ExceptionDict;
import com.credit.simulator.model.ControllerResponse;
import com.credit.simulator.util.Commands;

import static java.lang.String.format;

public class CalculateDataController implements IController {
    private static IController INSTANCE = null;

    private CalculateDataController() {
    }

    public static IController getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new CalculateDataController();
        }

        return INSTANCE;
    }

    @Override
    public ControllerResponse execute(String input) {
        return pathMapping(input);
    }

    private ControllerResponse pathMapping(String path) {
        return switch (path) {
            case Commands.INQUIRY -> inquiryCurrentLoanData();
            case Commands.CALCULATE -> calculateCurrentLoanData();
            default -> IController.defaultUnknownPathResponse(path);
        };
    }

    private ControllerResponse inquiryCurrentLoanData() {
        return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, sharedLoanData.toString());
    }

    private ControllerResponse calculateCurrentLoanData() {
        if (!sharedLoanData.isValid()) {
            return new ControllerResponse(ControllerResponse.StatusCode.ERROR, "Invalid loan data", ExceptionDict.CALCULATION_ERROR.e);
        }

        StringBuilder result = new StringBuilder();
        StringBuilder summary = new StringBuilder();

        result.append(format("==================================%n"));
        result.append(format("---     CALCULATION RESULT     ---%n"));
        result.append(format("==================================%n"));

        result.append(format("Total loan        : %d%n", sharedLoanData.getLoanAmount()));
        result.append(format("DP                : %d%n", sharedLoanData.getDp()));
        result.append('\n');

        double principalLoan = (double) sharedLoanData.getLoanAmount() - sharedLoanData.getDp();
        double interest = sharedLoanData.getType().baseInterest;
        double remainingLoan = getRemainingLoan(principalLoan, interest);

        double totalPaidAmount = 0;

        int tenor = sharedLoanData.getTenor();

        for (int year = 1; year <= tenor; year++) {
            result.append(format("------------ Year %d ------------%n", year));
            result.append(format("Principal loan[%d]      : %.2f%n", year, principalLoan));
            result.append(format("Interest Rate[%d]       : %.2f%n", year, interest));
            result.append(format("Remaining loan[%d]      : %.2f%n", year, remainingLoan));
            result.append('\n');

            double monthlyInstallment = remainingLoan / ((12 * tenor) - (12 * (year - 1)));
            double yearlyInstallment = 12 * monthlyInstallment;

            result.append(format("Monthly installment[%d] : %.2f%n", year, monthlyInstallment));
            result.append(format("Yearly installment[%d]  : %.2f%n", year, yearlyInstallment));
            result.append('\n');

            summary.append(format("Tahun %d     : %.2f/bulan, Suku Bunga: %.1f%%%n", year, monthlyInstallment, interest));
            totalPaidAmount += yearlyInstallment;

            //post calculations, skip if last loop
            if (year != tenor) {
                principalLoan = remainingLoan - yearlyInstallment;
                interest += (year % 2 == 1) ? 0.1 : 0.5;
                remainingLoan = getRemainingLoan(principalLoan, interest);
            }
        }

        result.append(format("-------------------------------%n"));
        result.append(summary.toString());
        result.append('\n');

        result.append(format("Monthly average        : %.2f%n", totalPaidAmount / (12 * tenor)));
        result.append(format("Total installments     : %.2f%n", totalPaidAmount));
        result.append(format("Total paid amount      : %.2f%n", totalPaidAmount + sharedLoanData.getDp()));
        result.append(format("-------------------------------%n"));

        return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, result.toString());

    }

    private static double getRemainingLoan(double principalLoan, double interest) {
        return principalLoan * (100 + interest) / 100;
    }


}
