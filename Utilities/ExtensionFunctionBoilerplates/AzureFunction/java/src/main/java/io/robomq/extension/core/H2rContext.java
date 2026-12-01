package io.robomq.extension.core;

import java.util.Map;

/**
 * H2R may put a JSON string in the request's {@value #PROPERTY_NAME} application property. It is copied to the reply
 * unchanged and never parsed, so H2R can add keys to it without a template change. You do not need to change this file.
 */
public final class H2rContext {
    public static final String PROPERTY_NAME = "h2rContext";

    private H2rContext() {
    }

    /** Copies {@value #PROPERTY_NAME} from the request's properties to the reply's, if the request has it. */
    public static void copy(Map<String, Object> requestProperties, Map<String, Object> replyProperties) {
        if (requestProperties != null && requestProperties.get(PROPERTY_NAME) != null) {
            replyProperties.put(PROPERTY_NAME, requestProperties.get(PROPERTY_NAME));
        }
    }
}
