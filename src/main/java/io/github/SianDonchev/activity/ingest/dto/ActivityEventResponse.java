package io.github.SianDonchev.activity.ingest.dto;

import io.github.SianDonchev.activity.domain.event.ActivityEventType;
import io.github.SianDonchev.activity.domain.event.TrainingType;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record ActivityEventResponse(
        UUID eventId,
        UUID userId,
        Instant occurredAt,
        LocalDate day,
        ActivityEventType type,
        TrainingType trainingType,
        Integer durationMinutes,
        Integer intensity,
        String notes,
        String source,
        Instant createdAt
) {}
