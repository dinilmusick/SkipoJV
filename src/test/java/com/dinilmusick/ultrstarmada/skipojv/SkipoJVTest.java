package com.dinilmusick.ultrstarmada.skipojv;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class SkipoJVTest {
    @Test
    void testSkipoParity() {
        SkipoApp app = new SkipoApp(new SkipoApp.SkipoAppContract("app1", "Kone", "0.1.0"));
        app.registerProvider("supabase", "db", Map.of("region", "us-east-1"));
        assertEquals("db", app.getProvider("supabase").get("kind"));
        app.floks().mountPanel("main", "Dashboard");
        app.registerTool("echo", x -> "echo:" + x);
        assertEquals("echo:ok", app.runTask("echo", "ok"));
        assertEquals(List.of("call:echo"), app.traces());
        assertEquals(Map.of("app", "Kone", "valid", true, "layers", 6, "panels", 1), app.status());
    }
}
