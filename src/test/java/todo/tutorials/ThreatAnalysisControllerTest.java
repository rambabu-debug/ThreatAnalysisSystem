package todo.tutorials;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ThreatAnalysisControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void dashboardContainsCoreSections() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Vulnerability Assessment &amp; Threat Analysis System")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Critical Security Findings")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("How to Secure the System")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Security Tools Catalog (Defensive Use)")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Networking Security Playbook (Long-Form Guide)")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Real-Time Defense Workflow")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("https://www.cisa.gov/cross-sector-cybersecurity-performance-goals")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("https://cheatsheetseries.owasp.org/cheatsheets/SQL_Injection_Prevention_Cheat_Sheet.html")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("https://cheatsheetseries.owasp.org/cheatsheets/Input_Validation_Cheat_Sheet.html")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("https://csrc.nist.gov/pubs/sp/800/207/final")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("https://csrc.nist.gov/pubs/sp/800/61/r2/final")));
    }
}

