package ai.penguincoach.handlermethod.guardrail;

public interface OutputGuardrailClient {

    OutputGuardrailResult check(String response);
}
