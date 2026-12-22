package ai.penguincoach.handlermethod.repository;

import ai.penguincoach.handlermethod.entity.LegalProcedure;
import ai.penguincoach.handlermethod.entity.LegalProcedureStep;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LegalProcedureStepRepository extends JpaRepository<LegalProcedureStep, Long> {

    List<LegalProcedureStep> findByProcedureOrderByStepOrder(LegalProcedure procedure);
}
