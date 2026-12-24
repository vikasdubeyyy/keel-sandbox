package com.sandbox.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.sandbox.legacy.OldClient;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
class OrderServiceTest {

    @Test
    void placesOrder() {
        OrderService service = new OrderService(new OldClient(), "host-1");
        assertEquals("OK:ORDER:A1:3", service.placeOrder("A1", 3));
    }

    @Test
    void zeroQuantityThrows() {
        OrderService service = new OrderService(new OldClient(), "host-1");
        assertThrows(IllegalArgumentException.class, () -> service.placeOrder("A1", 0));
    }

    @Test
    void blankHostThrows() {
        assertThrows(IllegalArgumentException.class, () -> new OrderService(new OldClient(), " "));
    }
}
