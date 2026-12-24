package com.sandbox.api;

public final class ClientConfig {
    private final String host;
    private final int timeoutMs;

    private ClientConfig(String host, int timeoutMs) {
        this.host = host;
        this.timeoutMs = timeoutMs;
    }

    public String host() {
        return host;
    }

    public int timeoutMs() {
        return timeoutMs;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String host;
        private int timeoutMs = 3000;

        private Builder() {
        }

        public Builder host(String host) {
            this.host = host;
            return this;
        }

        public Builder timeoutMs(int timeoutMs) {
            this.timeoutMs = timeoutMs;
            return this;
        }

        public ClientConfig build() {
            if (host == null || host.isBlank()) {
                throw new IllegalArgumentException("host required");
            }
            return new ClientConfig(host, timeoutMs);
        }
    }
}
