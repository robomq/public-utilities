package io.robomq.extension.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class H2rContextTest {
    @Test
    void contextIsCopiedUnchanged() {
        String context = "{\"extensionFunctionName\":\"License\",\"future\":[1,2]}";
        Map<String, Object> reply = new HashMap<>();
        H2rContext.copy(Map.of("h2rContext", context), reply);
        assertEquals(Map.of("h2rContext", context), reply);
    }

    @Test
    void otherPropertiesAreNotCopied() {
        Map<String, Object> reply = new HashMap<>();
        H2rContext.copy(Map.of("somethingElse", "x"), reply);
        assertTrue(reply.isEmpty());
    }

    @Test
    void missingPropertiesAreFine() {
        Map<String, Object> reply = new HashMap<>();
        H2rContext.copy(null, reply);
        assertTrue(reply.isEmpty());
    }
}
