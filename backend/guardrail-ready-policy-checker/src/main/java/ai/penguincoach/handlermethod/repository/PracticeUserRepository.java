package ai.penguincoach.handlermethod.repository;

import ai.penguincoach.handlermethod.entity.PracticeUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PracticeUserRepository extends JpaRepository<PracticeUser, Long> {
}
