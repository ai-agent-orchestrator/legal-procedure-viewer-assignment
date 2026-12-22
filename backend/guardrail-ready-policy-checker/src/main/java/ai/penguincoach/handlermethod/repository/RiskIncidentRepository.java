package ai.penguincoach.handlermethod.repository;

import ai.penguincoach.handlermethod.entity.RiskIncident;
import ai.penguincoach.handlermethod.incident.IncidentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RiskIncidentRepository extends JpaRepository<RiskIncident, Long> {

    List<RiskIncident> findTop50ByOrderByCreatedAtDesc();

    long countByStatus(IncidentStatus status);
}
