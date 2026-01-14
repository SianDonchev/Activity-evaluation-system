package io.github.SianDonchev.activity.ingest.dto;

import io.github.SianDonchev.activity.domain.event.ActivityEventType;
import io.github.SianDonchev.activity.domain.event.TrainingType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.UUID;

public record CreateActivityEventRequest(
        @NotNull UUID userId,
        @NotNull Instant occurredAt,
        @NotNull ActivityEventType type,

        TrainingType trainingType,

        @Min(1) @Max(1440) Integer durationMinutes,
        @Min(1) @Max(10) Integer intensity,

        @Size(max = 2000) String notes
) {}
