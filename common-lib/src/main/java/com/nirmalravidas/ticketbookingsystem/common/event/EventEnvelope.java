package com.nirmalravidas.ticketbookingsystem.common.event;

import java.time.Instant;
import java.util.UUID;

/**
 * Generic envelope used to transport events between services.
 *
 * @param <T> Actual event payload type.
 *
 * The envelope separates transport metadata from
 * the business event payload.
 */
public record EventEnvelope<T extends BaseEvent>(

        // Unique identifier of this event.
        UUID eventId,

        // Name of the originating service.
        String source,

        // Event type.
        String eventType,

        // Event schema version.
        int version,

        // Event creation timestamp.
        Instant occurredAt,

        // Request tracing identifier.
        String correlationId,

        // Actual business event data.
        T payload

) {

    /**
     * Wraps a domain event with transport metadata.
     */
    public static <T extends BaseEvent> EventEnvelope<T> of(
            String source,
            String correlationId,
            T payload
    ) {
        return new EventEnvelope<>(
                payload.eventId(),
                source,
                payload.eventType(),
                payload.version(),
                payload.occurredAt(),
                correlationId,
                payload
        );
    }

}

