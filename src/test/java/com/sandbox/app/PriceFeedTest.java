package com.sandbox.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PriceFeedTest {

    @Test
    void publishesFormattedPrices() {
        PriceFeed feed = new PriceFeed("host-1");
        assertEquals("OK:PRICE:EURUSD=1.50", feed.publish("EURUSD", 1.5));
        assertEquals("OK:PRICE:GBPUSD=10.00", feed.publish("GBPUSD", 10.0));
    }

    @Test
    void blankHostThrows() {
        assertThrows(IllegalArgumentException.class, () -> new PriceFeed(""));
    }
}
