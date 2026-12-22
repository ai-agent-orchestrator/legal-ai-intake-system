package ai.penguincoach.handlermethod.api;

import ai.penguincoach.handlermethod.dto.MarketingFunnelResponse;
import ai.penguincoach.handlermethod.service.MarketingDashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/dashboard")
public class MarketingDashboardController {
    private final MarketingDashboardService service;

    public MarketingDashboardController(MarketingDashboardService service) {
        this.service = service;
    }

    @GetMapping("/marketing-funnel")
    public MarketingFunnelResponse funnel() {
        return service.funnel();
    }
}
