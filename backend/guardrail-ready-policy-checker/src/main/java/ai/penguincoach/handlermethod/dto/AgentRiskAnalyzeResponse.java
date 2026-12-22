package ai.penguincoach.handlermethod.dto;

import java.util.List;

public record AgentRiskAnalyzeResponse(
        String decision,
        int riskScore,
        String riskLevel,
        List<String> signals,
        String recommendedAction,
        boolean guardrailReady,
        Long historyId,
        String traceId,
        ai.penguincoach.handlermethod.risk.AgentRiskScoring.Breakdown scoreBreakdown
) {
}
