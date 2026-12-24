package com.sandbox.api;

import java.util.ArrayList;
import java.util.List;

public final class Client implements AutoCloseable {
    private final ClientConfig config;
    private final List<Message> sent = new ArrayList<>();
    private boolean open = true;

    private Client(ClientConfig config) {
        this.config = config;
    }

    public static Client open(ClientConfig config) {
        if (config == null) {
            throw new IllegalArgumentException("config required");
        }
        return new Client(config);
    }

    public ClientConfig config() {
        return config;
    }

    public Response send(Message message) {
        if (!open) {
            throw new IllegalStateException("closed");
        }
        sent.add(message);
        return new Response("OK:" + message.body());
    }

    public List<Message> sent() {
        return List.copyOf(sent);
    }

    @Override
    public void close() {
        open = false;
    }
}
