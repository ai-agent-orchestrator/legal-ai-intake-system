package ai.penguincoach.handlermethod.api;

import ai.penguincoach.handlermethod.dto.LegalIntakeClassificationRequest;
import ai.penguincoach.handlermethod.dto.LegalIntakeClassificationResponse;
import ai.penguincoach.handlermethod.service.LegalIntakeRecordService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/intakes")
public class LegalIntakeClassificationController {
    private final LegalIntakeRecordService service;

    public LegalIntakeClassificationController(LegalIntakeRecordService service) {
        this.service = service;
    }

    @PostMapping("/classify-preview")
    public LegalIntakeClassificationResponse preview(@Valid @RequestBody LegalIntakeClassificationRequest request) {
        return service.classifyPreview(request);
    }
}
