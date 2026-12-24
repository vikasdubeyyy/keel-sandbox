package com.sandbox.legacy;

import java.util.ArrayList;
import java.util.List;

/** Deprecated client. Use com.sandbox.api.Client instead. */
@Deprecated
public class OldClient {
    private boolean connected;
    private final List<String> sent = new ArrayList<>();

    public void connect(String host) {
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("host required");
        }
        this.connected = true;
    }

    public String send(String msg) {
        if (!connected) {
            throw new IllegalStateException("not connected");
        }
        sent.add(msg);
        return "OK:" + msg;
    }

    public void close() {
        connected = false;
    }

    public List<String> sentMessages() {
        return List.copyOf(sent);
    }
}
