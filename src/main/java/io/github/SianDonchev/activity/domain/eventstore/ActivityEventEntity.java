package io.github.SianDonchev.activity.domain.eventstore;

import io.github.SianDonchev.activity.domain.event.ActivityEventType;
import io.github.SianDonchev.activity.domain.event.TrainingType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "activity_event")
public class ActivityEventEntity {

    @Id
    @Column(name = "event_id", nullable = false)
    private UUID eventId;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "occurred_at", nullable = false)
    private Instant occurredAt;

    @Column(name = "day", nullable = false)
    private LocalDate day;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 32)
    private ActivityEventType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "training_type", length = 32)
    private TrainingType trainingType;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Column(name = "intensity")
    private Integer intensity;

    @Column(name = "notes")
    private String notes;

    @Column(name = "source", nullable = false, length = 32)
    private String source = "MANUAL";

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "version", nullable = false)
    private int version = 0;

    protected ActivityEventEntity() {}

    public ActivityEventEntity(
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
    ) {
        this.eventId = eventId;
        this.userId = userId;
        this.occurredAt = occurredAt;
        this.day = day;
        this.type = type;
        this.trainingType = trainingType;
        this.durationMinutes = durationMinutes;
        this.intensity = intensity;
        this.notes = notes;
        this.source = (source == null ? "MANUAL" : source);
        this.createdAt = createdAt;
    }

    public UUID getEventId() { return eventId; }
    public UUID getUserId() { return userId; }
    public Instant getOccurredAt() { return occurredAt; }
    public LocalDate getDay() { return day; }
    public ActivityEventType getType() { return type; }
    public TrainingType getTrainingType() { return trainingType; }
    public Integer getDurationMinutes() { return durationMinutes; }
    public Integer getIntensity() { return intensity; }
    public String getNotes() { return notes; }
    public String getSource() { return source; }
    public Instant getCreatedAt() { return createdAt; }
    public int getVersion() { return version; }
}
