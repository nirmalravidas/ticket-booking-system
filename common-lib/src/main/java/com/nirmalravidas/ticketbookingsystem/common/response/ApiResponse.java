package com.nirmalravidas.ticketbookingsystem.common.response;

import java.time.Instant;

/**
 * Generic API response wrapper shared across microservices.
 *
 * @param <T> Type of response data.
 *
 * This class provides a consistent response structure
 * without coupling services to each other's business DTOs.
 */
public record ApiResponse<T>(

        // Indicates whether the operation was successful.
        boolean success,

        // Human-readable response message.
        String message,

        // Actual response payload.
        T data,

        // Time when the response was created.
        Instant timestamp

) {

    /**
     * Creates a successful response containing data.
     */
    public static <T> ApiResponse<T> success(
            String message,
            T data
    ) {
        return new ApiResponse<>(true, message, data, Instant.now()
        );
    }

    /**
     * Creates a successful response without a payload.
     */
    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(true, message, null, Instant.now()
        );
    }

    /**
     * Creates a failed response.
     */
    public static <T> ApiResponse<T> failure(String message) {
        return new ApiResponse<>(false, message, null, Instant.now()
        );
    }

}
