package todo.tutorials.controller;

import todo.tutorials.service.ThreatAnalysisContentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ThreatAnalysisController {

    private final ThreatAnalysisContentService contentService;

    public ThreatAnalysisController(ThreatAnalysisContentService contentService) {
        this.contentService = contentService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("title", contentService.getProjectTitle());
        model.addAttribute("summary", contentService.getProjectSummary());
        model.addAttribute("tools", contentService.getTools());
        model.addAttribute("securityToolsCatalog", contentService.getSecurityToolsCatalog());
        model.addAttribute("findings", contentService.getFindings());
        model.addAttribute("mitigations", contentService.getMitigations());
        model.addAttribute("securityPractices", contentService.getSystemSecurityPractices());
        model.addAttribute("networkingGuide", contentService.getNetworkingDefenseGuide());
        model.addAttribute("realtimeDefenseActions", contentService.getRealtimeDefenseActions());
        model.addAttribute("ethicalNotice", contentService.getEthicalNotice());
        return "report";
    }
}

