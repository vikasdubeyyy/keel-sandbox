package com.sandbox.app;

import com.sandbox.legacy.OldClient;

@SuppressWarnings("deprecation")
public class HealthChecker {
    private final String host;

    public HealthChecker(String host) {
        this.host = host;
    }

    public String check() {
        OldClient client = new OldClient();
        try {
            client.connect(host);
            String response = client.send("PING");
            return response.startsWith("OK:") ? "UP" : "DOWN";
        } catch (IllegalArgumentException e) {
            return "DOWN";
        } finally {
            client.close();
        }
    }
}
