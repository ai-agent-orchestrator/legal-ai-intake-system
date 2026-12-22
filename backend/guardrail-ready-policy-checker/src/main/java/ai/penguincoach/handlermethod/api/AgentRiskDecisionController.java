package ai.penguincoach.handlermethod.api;

import ai.penguincoach.handlermethod.dto.AgentRiskAnalyzeRequest;
import ai.penguincoach.handlermethod.dto.AgentRiskAnalyzeResponse;
import ai.penguincoach.handlermethod.service.AgentRiskDecisionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agent/risk")
public class AgentRiskDecisionController {

    private final AgentRiskDecisionService agentRiskDecisionService;

    public AgentRiskDecisionController(AgentRiskDecisionService agentRiskDecisionService) {
        this.agentRiskDecisionService = agentRiskDecisionService;
    }

    @PostMapping("/analyze")
    public AgentRiskAnalyzeResponse analyze(@RequestBody AgentRiskAnalyzeRequest request) {
        return agentRiskDecisionService.analyze(request);
    }
}
