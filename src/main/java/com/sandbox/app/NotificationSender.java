package com.sandbox.app;

import com.sandbox.legacy.OldClient;

@SuppressWarnings("deprecation")
public class NotificationSender {
    private final OldClient client = new OldClient();

    public NotificationSender(String host) {
        client.connect(host);
    }

    public boolean notifyUser(String user, String text) {
        String response = client.send("NOTIFY:" + user + ":" + text);
        return response.startsWith("OK:");
    }

    public void close() {
        client.close();
    }
}
