package io.github.SianDonchev.activity.domain.event;

import io.github.SianDonchev.activity.domain.eventstore.ActivityEventEntity;
import io.github.SianDonchev.activity.domain.eventstore.ActivityEventRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) // IMPORTANT
class ActivityEventRepositoryTest {

    @Container
    static final PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("activity_eval")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", postgres::getJdbcUrl);
        r.add("spring.datasource.username", postgres::getUsername);
        r.add("spring.datasource.password", postgres::getPassword);

        // Make sure Flyway runs for @DataJpaTest as well
        r.add("spring.flyway.enabled", () -> true);

        // Validate mappings against Flyway schema
        r.add("spring.jpa.hibernate.ddl-auto", () -> "validate");
    }

    @Autowired
    ActivityEventRepository repo;

    @Test
    void save_and_query_by_day_range() {
        UUID userId = UUID.randomUUID();
        Instant occurredAt = Instant.parse("2026-01-14T10:15:30Z");
        LocalDate day = LocalDate.ofInstant(occurredAt, ZoneOffset.UTC);

        repo.saveAndFlush(new ActivityEventEntity(
                UUID.randomUUID(),
                userId,
                occurredAt,
                day,
                ActivityEventType.TRAINING,
                TrainingType.STRENGTH,
                45,
                7,
                "Leg day",
                "MANUAL",
                Instant.now()
        ));

        List<ActivityEventEntity> found =
                repo.findByUserIdAndDayBetweenOrderByOccurredAtAsc(userId, day, day);

        assertThat(found).hasSize(1);
        assertThat(found.get(0).getUserId()).isEqualTo(userId);
        assertThat(found.get(0).getType()).isEqualTo(ActivityEventType.TRAINING);
    }
}
