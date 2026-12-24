package com.sandbox.app;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NotificationSenderTest {

    @Test
    void notifiesUser() {
        NotificationSender sender = new NotificationSender("host-1");
        assertTrue(sender.notifyUser("alice", "hello"));
    }

    @Test
    void nullHostThrows() {
        assertThrows(IllegalArgumentException.class, () -> new NotificationSender(null));
    }
}
