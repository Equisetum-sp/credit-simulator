package com.credit.simulator.view.impl;

import com.credit.simulator.controller.IController;
import com.credit.simulator.model.VehicleLoan;
import com.credit.simulator.util.Commands;
import com.credit.simulator.util.Constants;
import com.credit.simulator.view.ProcessView;
import com.credit.simulator.view.BaseView;

import static java.lang.String.format;

public class ShowCommandView extends ProcessView {
    @Override
    protected void showProcess() {
        System.out.println("\f");
        BaseView.showSeparator();

        System.out.println();
        showSubtitle("System Commands");
        String commandFormat = "%s\t\t%s%n";
        System.out.printf(commandFormat, Commands.SHOW, "Show all available commands");
        System.out.printf(commandFormat, Commands.EXIT, "Exit and end program");
        System.out.println();

        showSubtitle("Data Processing Commands");
        System.out.printf(commandFormat, Commands.LOAD, format("Load existing data from %s. Upon success, automatically execute '%s' command", Constants.TARGET_URI, Commands.CALCULATE));
        System.out.printf(commandFormat, Commands.CALCULATE, "Show current loan data and calculation result");
        System.out.println();

        showSubtitle("Manual Data Input Commands");
        String manualFormat = "%s %s\t\t%s%n";
        System.out.printf(manualFormat, Commands.TYPE, format("<'%s' | '%s'>", VehicleLoan.Type.MOBIL.label, VehicleLoan.Type.MOTOR.label), "Set or modify vehicle type");
        System.out.printf(manualFormat, Commands.STATUS, format("<'%s' | '%s'>", VehicleLoan.Status.BARU.label, VehicleLoan.Status.BEKAS.label), "Set or modify vehicle status");
        System.out.printf(manualFormat, Commands.YEAR, "<year>", "Set or modify vehicle year (require 'kondisi' to be set first)");
        System.out.printf(manualFormat, Commands.AMOUNT, "<loan_amount>", "Set or modify loan amount. Must not exceed " + Constants.MAX_LOAN_AMOUNT);
        System.out.printf(manualFormat, Commands.TENOR, "<tenor>", "Set or modify loan tenor, Must be between 1-6 years");
        System.out.printf(manualFormat, Commands.DP, "<dp_amount>", "Set or modify loan dp");
        System.out.println();
        BaseView.showSeparator();
        System.out.println();
    }

    @Override
    public IController initController() {
        return null;
    }
}
