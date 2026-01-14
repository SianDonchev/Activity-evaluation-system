package io.github.SianDonchev.activity.domain.event;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ActivityEventRepositoryTest {

    @Autowired
    ActivityEventRepository repo;

    @Test
    void saves_and_reads_event() {
        UUID userId = UUID.fromString("00000000-0000-0000-0000-000000000001");

        ActivityEvent e = new ActivityEvent(
                userId,
                ActivityEventType.TRAINING,
                LocalDate.of(2026, 1, 13),
                Map.of("minutes", 45, "rpe", 7, "modality", "RUN")
        );

        repo.saveAndFlush(e);

        var events = repo.findByUserIdOrderByOccurredOnAsc(userId);
        assertThat(events).hasSize(1);
        assertThat(events.getFirst().getType()).isEqualTo(ActivityEventType.TRAINING);
        assertThat(events.getFirst().getDetails()).containsEntry("minutes", 45);
    }
}
