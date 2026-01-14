package io.github.SianDonchev.activity.ingest.controllers;

import io.github.SianDonchev.activity.domain.event.ActivityEventType;
import io.github.SianDonchev.activity.domain.eventstore.ActivityEventEntity;
import io.github.SianDonchev.activity.domain.eventstore.ActivityEventRepository;
import io.github.SianDonchev.activity.ingest.dto.ActivityEventResponse;
import io.github.SianDonchev.activity.ingest.dto.CreateActivityEventRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/events")
public class ActivityEventController {

    private final ActivityEventRepository repo;

    public ActivityEventController(ActivityEventRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ActivityEventResponse create(@RequestBody @Valid CreateActivityEventRequest req) {
        // v1: compute "day" in UTC. Later you can use user timezone.
        LocalDate day = LocalDate.ofInstant(req.occurredAt(), ZoneOffset.UTC);

        // v1 invariants (simple but correct)
        if (req.type() == ActivityEventType.REST) {
            if (req.durationMinutes() != null || req.intensity() != null || req.trainingType() != null) {
                throw new IllegalArgumentException("REST event must not include durationMinutes/intensity/trainingType");
            }
        } else { // TRAINING
            if (req.durationMinutes() == null || req.intensity() == null) {
                throw new IllegalArgumentException("TRAINING event must include durationMinutes and intensity");
            }
        }

        UUID eventId = UUID.randomUUID();
        Instant now = Instant.now();

        ActivityEventEntity saved = repo.save(new ActivityEventEntity(
                eventId,
                req.userId(),
                req.occurredAt(),
                day,
                req.type(),
                req.trainingType(),
                req.durationMinutes(),
                req.intensity(),
                req.notes(),
                "MANUAL",
                now
        ));

        return toResponse(saved);
    }

    @GetMapping
    public List<ActivityEventResponse> list(
            @RequestParam UUID userId,
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
    ) {
        return repo.findByUserIdAndDayBetweenOrderByOccurredAtAsc(userId, from, to)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ActivityEventResponse toResponse(ActivityEventEntity e) {
        return new ActivityEventResponse(
                e.getEventId(),
                e.getUserId(),
                e.getOccurredAt(),
                e.getDay(),
                e.getType(),
                e.getTrainingType(),
                e.getDurationMinutes(),
                e.getIntensity(),
                e.getNotes(),
                e.getSource(),
                e.getCreatedAt()
        );
    }
}
