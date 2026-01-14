package io.github.SianDonchev.activity.domain.eventstore;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface ActivityEventRepository extends JpaRepository<ActivityEventEntity, UUID> {

    List<ActivityEventEntity> findByUserIdAndDayBetweenOrderByOccurredAtAsc(
            UUID userId,
            LocalDate from,
            LocalDate to
    );
}
