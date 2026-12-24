package com.sandbox.app;

import com.sandbox.legacy.OldClient;
import java.util.List;

@SuppressWarnings("deprecation")
public class ReportExporter {
    private final String host;

    public ReportExporter(String host) {
        this.host = host;
    }

    public int export(List<String> lines) {
        OldClient client = new OldClient();
        try {
            client.connect(host);
            int count = 0;
            for (String line : lines) {
                client.send("ROW:" + line);
                count++;
            }
            return count;
        } finally {
            client.close();
        }
    }
}
