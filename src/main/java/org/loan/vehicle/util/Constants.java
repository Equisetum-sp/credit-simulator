package org.loan.vehicle.util;

import java.time.Year;

public class Constants {
    public static final int NEW_MIN_YEAR = Year.now().getValue() - 1;
    public static final long MAX_LOAN_AMOUNT = 1000000000;

    private Constants() {
    }
}
