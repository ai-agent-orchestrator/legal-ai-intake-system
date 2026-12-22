package ai.penguincoach.handlermethod.support;

public final class IncidentNotFoundException extends RuntimeException {
    public IncidentNotFoundException() { super("Incident not found"); }
}
