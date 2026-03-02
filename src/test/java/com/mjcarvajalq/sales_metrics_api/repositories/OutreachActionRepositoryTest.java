package com.mjcarvajalq.sales_metrics_api.repositories;

import com.mjcarvajalq.sales_metrics_api.model.ActionType;
import com.mjcarvajalq.sales_metrics_api.model.OutreachAction;
import com.mjcarvajalq.sales_metrics_api.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class OutreachActionRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private OutreachActionRepository outreachActionRepository;

    private User user1;
    private User user2;
    private LocalDateTime testDateTime;

    @BeforeEach
    void setUp() {
        testDateTime = LocalDateTime.of(2026, 2, 16, 10, 0);

        user1 = User.builder()
                .name("User One")
                .email("user1@example.com")
                .build();
        entityManager.persist(user1);

        user2 = User.builder()
                .name("User Two")
                .email("user2@example.com")
                .build();
        entityManager.persist(user2);

        entityManager.flush();
    }

    @Test
    @DisplayName("findByUserId - Returns matching actions for user")
    void findByUserId_ReturnsMatchingActions() {
        OutreachAction action1 = OutreachAction.builder()
                .type(ActionType.EMAIL)
                .dateTime(testDateTime)
                .notes("First action")
                .user(user1)
                .build();
        entityManager.persist(action1);

        OutreachAction action2 = OutreachAction.builder()
                .type(ActionType.MEETING)
                .dateTime(testDateTime.plusDays(1))
                .notes("Second action")
                .user(user1)
                .build();
        entityManager.persist(action2);

        entityManager.flush();

        List<OutreachAction> result = outreachActionRepository.findByUserId(user1.getId());

        assertThat(result).hasSize(2);
        assertThat(result).extracting(OutreachAction::getType)
                .containsExactlyInAnyOrder(ActionType.EMAIL, ActionType.MEETING);
        assertThat(result).allMatch(action -> action.getUser().getId().equals(user1.getId()));
    }

    @Test
    @DisplayName("findByUserId - Returns empty list when no actions exist")
    void findByUserId_NoMatches_ReturnsEmptyList() {
        List<OutreachAction> result = outreachActionRepository.findByUserId(user1.getId());

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("findByUserId - Returns only actions for specified user")
    void findByUserId_MultipleUsers_ReturnsOnlyMatchingUser() {
        OutreachAction user1Action = OutreachAction.builder()
                .type(ActionType.EMAIL)
                .dateTime(testDateTime)
                .notes("User 1 action")
                .user(user1)
                .build();
        entityManager.persist(user1Action);

        OutreachAction user2Action = OutreachAction.builder()
                .type(ActionType.CONNECTION)
                .dateTime(testDateTime)
                .notes("User 2 action")
                .user(user2)
                .build();
        entityManager.persist(user2Action);

        entityManager.flush();

        List<OutreachAction> result = outreachActionRepository.findByUserId(user1.getId());

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getUser().getId()).isEqualTo(user1.getId());
        assertThat(result.get(0).getType()).isEqualTo(ActionType.EMAIL);
        assertThat(result.get(0).getNotes()).isEqualTo("User 1 action");
    }
}
