package ai.penguincoach.handlermethod.repository;

import ai.penguincoach.handlermethod.entity.LegalFormTemplate;
import ai.penguincoach.handlermethod.entity.LegalProcedure;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LegalFormTemplateRepository extends JpaRepository<LegalFormTemplate, Long> {

    List<LegalFormTemplate> findByProcedureOrderByFormCode(LegalProcedure procedure);

    Optional<LegalFormTemplate> findByFormCode(String formCode);
}
