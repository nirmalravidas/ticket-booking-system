package com.nirmalravidas.ticketbookingsystem.common.error;

/**
 * Defines common technical error codes.
 *
 * Business-specific error codes should remain inside
 * their respective microservices.
 */
public enum ErrorCode {

    // Generic request errors.
    INVALID_REQUEST("COMMON_001", "Invalid request"),
    VALIDATION_FAILED("COMMON_002", "Validation failed"),
    RESOURCE_NOT_FOUND("COMMON_003", "Resource not found"),

    // Authentication and authorization errors.
    UNAUTHORIZED("COMMON_004", "Authentication required"),
    FORBIDDEN("COMMON_005", "Access denied"),

    // General system errors.
    INTERNAL_SERVER_ERROR("COMMON_006", "Internal server error"),
    SERVICE_UNAVAILABLE("COMMON_007", "Service temporarily unavailable"),

    // Request processing errors.
    DUPLICATE_REQUEST("COMMON_008", "Duplicate request"),
    REQUEST_TIMEOUT("COMMON_009", "Request timed out");

    // Stable machine-readable error identifier.
    private final String code;

    // Default human-readable error message.
    private final String defaultMessage;

    /**
     * Initializes the error code and its default message.
     */
    ErrorCode(String code, String defaultMessage) {
        this.code = code;
        this.defaultMessage = defaultMessage;
    }

    public String getCode() {
        return code;
    }

    public String getDefaultMessage() {
        return defaultMessage;
    }

}