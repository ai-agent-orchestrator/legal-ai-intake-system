package ai.penguincoach.handlermethod.guardrail;

import ai.penguincoach.handlermethod.dto.AgentRiskAnalyzeRequest;

public interface GuardrailDecisionClient {

    GuardrailDecisionResult check(AgentRiskAnalyzeRequest request);
}
