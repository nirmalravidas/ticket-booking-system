package com.nirmalravidas.ticketbookingsystem.common.event;

import java.time.Instant;
import java.util.UUID;

/**
 * Contract implemented by events published by microservices.
 *
 * Each event must have a unique identifier, event type
 * and occurrence timestamp.
 */
public interface BaseEvent {

    /**
     * Returns the unique event identifier.
     */
    UUID eventId();

    /**
     * Returns the event occurrence time.
     */
    Instant occurredAt();

    /**
     * Returns the event type.
     *
     * Example: BOOKING_CONFIRMED
     */
    String eventType();

    /**
     * Returns the event schema version.
     */
    int version();

}
