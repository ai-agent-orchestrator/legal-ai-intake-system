package ai.penguincoach.handlermethod.repository;

import ai.penguincoach.handlermethod.entity.IntakeEvent;
import ai.penguincoach.handlermethod.legal.IntakeEventType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IntakeEventRepository extends JpaRepository<IntakeEvent, String> {
    long countByEventType(IntakeEventType eventType);
}
