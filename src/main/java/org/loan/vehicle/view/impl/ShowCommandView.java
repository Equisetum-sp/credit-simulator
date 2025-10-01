package org.loan.vehicle.view.impl;

import org.loan.vehicle.model.VehicleLoan;
import org.loan.vehicle.util.Commands;
import org.loan.vehicle.view.DataView;
import org.loan.vehicle.view.IView;

import static java.lang.String.format;

public class ShowCommandView extends DataView {
    @Override
    protected void showData() {
        System.out.println("\f");
        IView.showSeparator();

        System.out.println();
        showSubtitle("System Commands");
        String commandFormat = "%s\t\t%s%n";
        System.out.printf(commandFormat, Commands.SHOW, "Show all available commands");
        System.out.printf(commandFormat, Commands.EXIT, "Exit and end program");
        System.out.println();

        showSubtitle("Data Commands");
        System.out.printf(commandFormat, Commands.LOAD, "Load existing data from API");
        System.out.printf(commandFormat, Commands.CALCULATE, "Show current loan data and calculation result");
        System.out.println();

        showSubtitle("Manual Input Commands");
        String manualFormat = "%s %s\t\t%s%n";
        System.out.printf(manualFormat, Commands.TYPE, format("<'%s' | '%s'>", VehicleLoan.Type.MOBIL.label, VehicleLoan.Type.MOTOR.label), "Set or modify vehicle type");
        System.out.printf(manualFormat, Commands.STATUS, format("<'%s' | '%s'>", VehicleLoan.Status.BARU.label, VehicleLoan.Status.BEKAS.label), "Set or modify vehicle status");
        System.out.printf(manualFormat, Commands.YEAR, "<year>", "Set or modify vehicle year (require 'kondisi' to be set first)");
        System.out.printf(manualFormat, Commands.AMOUNT, "<loan_amount>", "Set or modify loan amount. Must not exceed 1000000000");
        System.out.printf(manualFormat, Commands.TENOR, "<tenor>", "Set or modify loan tenor, Must be between 1-6 years");
        System.out.printf(manualFormat, Commands.DP, "<dp_amount>", "Set or modify loan dp");
        System.out.println();
        IView.showSeparator();
        System.out.println();
    }
}
