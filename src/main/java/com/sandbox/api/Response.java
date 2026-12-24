package com.sandbox.api;

public record Response(String body) {
    public boolean ok() {
        return body != null && body.startsWith("OK:");
    }
}
