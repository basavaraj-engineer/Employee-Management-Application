package com.application.util;

import org.slf4j.MDC;

public class MDCUtil {

    private MDCUtil() {
    }

    public static void setCorrelationId(String correlationId) {
        MDC.put("correlationId", correlationId);
    }

    public static String getCorrelationId() {
        return MDC.get("correlationId");
    }

    public static void clear() {
        MDC.remove("correlationId");
    }
}
