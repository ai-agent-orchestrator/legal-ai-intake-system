package ai.penguincoach.handlermethod.service;

import ai.penguincoach.handlermethod.dto.AdminDashboardSummaryResponse;
import ai.penguincoach.handlermethod.dto.SecurityEventHistoryResponse;
import ai.penguincoach.handlermethod.repository.AgentRunHistoryRepository;
import ai.penguincoach.handlermethod.repository.AgentRiskHistoryRepository;
import ai.penguincoach.handlermethod.repository.SecurityEventHistoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminDashboardService {

    private final AgentRunHistoryRepository agentRunHistoryRepository;
    private final AgentRiskHistoryRepository agentRiskHistoryRepository;
    private final SecurityEventHistoryRepository securityEventHistoryRepository;
    private final AgentRiskHistoryQueryService agentRiskHistoryQueryService;
    private final RiskIncidentService riskIncidentService;

    public AdminDashboardService(AgentRunHistoryRepository agentRunHistoryRepository,
                                 AgentRiskHistoryRepository agentRiskHistoryRepository,
                                 SecurityEventHistoryRepository securityEventHistoryRepository,
                                 AgentRiskHistoryQueryService agentRiskHistoryQueryService,
                                 RiskIncidentService riskIncidentService) {
        this.agentRunHistoryRepository = agentRunHistoryRepository;
        this.agentRiskHistoryRepository = agentRiskHistoryRepository;
        this.securityEventHistoryRepository = securityEventHistoryRepository;
        this.agentRiskHistoryQueryService = agentRiskHistoryQueryService;
        this.riskIncidentService = riskIncidentService;
    }

    @Transactional(readOnly = true)
    public AdminDashboardSummaryResponse summary() {
        return new AdminDashboardSummaryResponse(
                agentRunHistoryRepository.count(),
                agentRiskHistoryRepository.count(),
                securityEventHistoryRepository.count(),
                riskIncidentService.countOpen(),
                agentRiskHistoryQueryService.summarize()
        );
    }

    @Transactional(readOnly = true)
    public List<SecurityEventHistoryResponse> recentSecurityEvents() {
        return securityEventHistoryRepository.findTop50ByOrderByCreatedAtDesc()
                .stream()
                .map(SecurityEventHistoryResponse::from)
                .toList();
    }
}
