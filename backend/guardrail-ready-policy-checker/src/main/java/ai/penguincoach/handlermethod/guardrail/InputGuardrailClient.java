package ai.penguincoach.handlermethod.guardrail;

public interface InputGuardrailClient {

    InputGuardrailResult check(String message);
}
