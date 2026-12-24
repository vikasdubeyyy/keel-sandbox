package com.sandbox.app;

import com.sandbox.legacy.OldClient;

@SuppressWarnings("deprecation")
public class PriceFeed {
    private final OldClient client = new OldClient();

    public PriceFeed(String host) {
        client.connect(host);
    }

    public String publish(String symbol, double price) {
        return client.send("PRICE:" + symbol + "=" + PriceFormatter.format(price));
    }

    public void close() {
        client.close();
    }
}
