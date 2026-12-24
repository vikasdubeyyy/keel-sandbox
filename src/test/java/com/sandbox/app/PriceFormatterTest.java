package com.sandbox.app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PriceFormatterTest {

    @Test
    void formatsWithTwoDecimals() {
        assertEquals("1.50", PriceFormatter.format(1.5));
        assertEquals("10.00", PriceFormatter.format(10.0));
    }
}
