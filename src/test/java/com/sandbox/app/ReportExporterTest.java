package com.sandbox.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReportExporterTest {

    @Test
    void exportsAllLines() {
        ReportExporter exporter = new ReportExporter("host-1");
        assertEquals(3, exporter.export(List.of("a", "b", "c")));
    }

    @Test
    void exportsNothingForEmptyList() {
        ReportExporter exporter = new ReportExporter("host-1");
        assertEquals(0, exporter.export(List.of()));
    }

    @Test
    void blankHostFailsAtExportTime() {
        ReportExporter exporter = new ReportExporter(" ");
        assertThrows(IllegalArgumentException.class, () -> exporter.export(List.of("a")));
    }
}
