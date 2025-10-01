package org.loan.vehicle.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.loan.vehicle.util.Constants;

import java.time.Year;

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

    @JsonProperty("vehicleType")
    private Type type = null;

    @JsonProperty("vehicleCondition")
    private Status status = null;

    @JsonProperty("vehicleYear")
    private int year = -1;

    @JsonProperty("totalLoanAmount")
    private long loanAmount = -1;

    @JsonProperty("loanTenure")
    private int tenor = -1;

    @JsonProperty("downPayment")
    private long dp = -1;

    public void paste(VehicleLoan loan) {
        type = loan.getType();
        status = loan.getStatus();
        year = loan.getYear();
        loanAmount = loan.getLoanAmount();
        tenor = loan.getTenor();
        dp = loan.getDp();
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        builder.append("Type    : ").append(type.label)
                .append("\nStatus  : ").append(status.label)
                .append("\nYear    : ").append(year)
                .append("\nAmount  : ").append(loanAmount)
                .append("\nTenor   : ").append(tenor)
                .append("\nDp      : ").append(dp);

        return builder.toString();
    }

    public boolean isValid(){
        if (type == null || status == null) return false;
        if (year < 999 || year > 9999) return false;
        if (status == Status.BARU && year < Year.now().getValue() - 1) return false;
        if (loanAmount > Constants.MAX_LOAN_AMOUNT) return false;
        if (tenor < 1 || tenor > 6) return false;
        return dp <= loanAmount && dp >= (status.dpRate * loanAmount / 100);
    }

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
