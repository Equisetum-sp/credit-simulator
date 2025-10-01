package org.loan.vehicle.model;

import static java.lang.String.format;

public class VehicleLoan {
    public enum Type {
        MOBIL("mobil", 8),
        MOTOR("motor", 9);

        public final String label;
        public final int baseInterest;

        Type(String label, int baseInterest) {
            this.label = label;
            this.baseInterest = baseInterest;
        }
    }

    public enum Status {
        BARU("baru", 35),
        BEKAS("bekas", 25);

        public final String label;
        public final int dpRate;

        Status(String label, int dpRate) {
            this.label = label;
            this.dpRate = dpRate;
        }
    }

    private Type type = null;
    private Status status = null;
    private int year = -1;
    private long loanAmount = -1;
    private int tenor = -1;
    private long dp = -1;

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public long getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(long loanAmount) {
        this.loanAmount = loanAmount;
    }

    public int getTenor() {
        return tenor;
    }

    public void setTenor(int tenor) {
        this.tenor = tenor;
    }

    public long getDp() {
        return dp;
    }

    public void setDp(long dp) {
        this.dp = dp;
    }
}
