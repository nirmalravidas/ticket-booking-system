package com.nirmalravidas.ticketbookingsystem.common.error;

import java.time.Instant;

/**
 * Standardized error response shared by microservices.
 *
 * This record contains technical error information.
 * It does not contain service-specific business entities.
 */
public record ErrorResponse(

        // Time at which the error occurred.
        Instant timestamp,

        // Machine-readable error identifier.
        String code,

        // Human-readable error description.
        String message,

        // API path where the error occurred.
        String path,

        // Identifier used to trace a request across services.
        String correlationId

) {

    /**
     * Creates an error response using the default message.
     */
    public static ErrorResponse of(
            ErrorCode errorCode,
            String path,
            String correlationId
    ) {
        return new ErrorResponse(
                Instant.now(),
                errorCode.getCode(),
                errorCode.getDefaultMessage(),
                path,
                correlationId
        );
    }

    /**
     * Creates an error response with a custom message.
     */
    public static ErrorResponse of(
            ErrorCode errorCode,
            String message,
            String path,
            String correlationId
    ) {
        return new ErrorResponse(
                Instant.now(),
                errorCode.getCode(),
                message,
                path,
                correlationId
        );
    }

}
