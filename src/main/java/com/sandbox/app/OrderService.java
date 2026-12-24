package com.sandbox.app;

import com.sandbox.legacy.OldClient;

@SuppressWarnings("deprecation")
public class OrderService {
    private final OldClient client;

    public OrderService(OldClient client, String host) {
        this.client = client;
        this.client.connect(host);
    }

    public String placeOrder(String id, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("qty must be positive");
        }
        return client.send("ORDER:" + id + ":" + qty);
    }

    public void shutdown() {
        client.close();
    }
}
