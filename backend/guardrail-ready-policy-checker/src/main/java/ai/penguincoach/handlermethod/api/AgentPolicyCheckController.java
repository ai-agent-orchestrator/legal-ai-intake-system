package ai.penguincoach.handlermethod.api;

import ai.penguincoach.handlermethod.dto.AgentPolicyCheckResponse;
import ai.penguincoach.handlermethod.dto.AgentPracticeRequest;
import ai.penguincoach.handlermethod.guardrail.AgentPolicyCheckService;
import ai.penguincoach.handlermethod.guardrail.AgentPolicyDecision;
import ai.penguincoach.handlermethod.support.TraceContext;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agent")
public class AgentPolicyCheckController {

    private final AgentPolicyCheckService agentPolicyCheckService;

    public AgentPolicyCheckController(AgentPolicyCheckService agentPolicyCheckService) {
        this.agentPolicyCheckService = agentPolicyCheckService;
    }

    @PostMapping("/policy-check")
    public AgentPolicyCheckResponse policyCheck(@RequestBody(required = false) AgentPracticeRequest request) {
        AgentPolicyDecision decision = agentPolicyCheckService.check(request);

        return new AgentPolicyCheckResponse(
                decision.decision().name(),
                decision.policyName(),
                decision.reason(),
                decision.allowed(),
                decision.guardrailReady(),
                TraceContext.currentTraceId()
        );
    }
}
