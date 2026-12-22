package ai.penguincoach.handlermethod.repository;

import ai.penguincoach.handlermethod.entity.AgentRunHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgentRunHistoryRepository extends JpaRepository<AgentRunHistory, Long> {
}
