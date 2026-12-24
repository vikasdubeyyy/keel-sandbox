package com.sandbox.api;

public record Message(String body) {
    public static Message of(String body) {
        return new Message(body);
    }
}
