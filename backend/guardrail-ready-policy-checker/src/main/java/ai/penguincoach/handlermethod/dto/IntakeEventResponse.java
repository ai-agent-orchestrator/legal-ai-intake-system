package ai.penguincoach.handlermethod.dto;

import ai.penguincoach.handlermethod.entity.IntakeEvent;
import ai.penguincoach.handlermethod.legal.IntakeEventType;
import java.time.Instant;

public record IntakeEventResponse(String eventId, IntakeEventType eventType, String sessionId, Long intakeId,
                                  Instant receivedAt, boolean created) {
    public static IntakeEventResponse from(IntakeEvent event, boolean created) {
        return new IntakeEventResponse(event.getEventId(), event.getEventType(), event.getSessionId(),
                event.getIntakeId(), event.getReceivedAt(), created);
    }
}
