package com.sandbox.app;

import java.util.Locale;

public final class PriceFormatter {
    private PriceFormatter() {
    }

    public static String format(double price) {
        long cents = (long) (price * 100);
        return String.format(Locale.ROOT, "%d.%02d", cents / 100, cents % 100);
    }
}
