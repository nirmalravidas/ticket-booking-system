package com.nirmalravidas.ticketbookingsystem.common.constants;

/**
 * Centralized application constants.
 *
 * Keeping commonly reused values here avoids duplicate
 * string literals across different microservices.
 */
public final class AppConstants {

    /**
     * Private constructor prevents object creation.
     * This class contains only static constants.
     */
    private AppConstants() {
        throw new UnsupportedOperationException(
                "Utility class cannot be instantiated"
        );
    }

    // API version used by REST endpoints.
    public static final String API_VERSION = "/api/v1";

    // Standard HTTP header names.
    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String CORRELATION_ID_HEADER = "X-Correlation-ID";
    public static final String IDEMPOTENCY_KEY_HEADER = "Idempotency-Key";

    // JWT authorization prefix.
    public static final String BEARER_PREFIX = "Bearer ";

    // Common date-time format.
    public static final String ISO_DATE_TIME_FORMAT =  "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";

}