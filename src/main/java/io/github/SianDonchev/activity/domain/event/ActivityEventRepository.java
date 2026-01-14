package io.github.SianDonchev.activity.domain.event;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface ActivityEventRepository extends JpaRepository<ActivityEvent, UUID> {
    List<ActivityEvent> findByUserIdOrderByOccurredOnAsc(UUID userId);

    boolean existsByUserIdAndOccurredOn(UUID userId, LocalDate occurredOn);
}
