package todo.tutorials.service;

import todo.tutorials.model.ReportSection;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ThreatAnalysisContentService {

    public String getProjectTitle() {
        return "Vulnerability Assessment & Threat Analysis System";
    }

    public String getProjectSummary() {
        return "A defensive security operations guide that centralizes network-layer risk awareness, hardening controls, and real-time response practices in one deployable interface.";
    }

    public List<String> getTools() {
        return List.of(
                "Wireshark for packet-level traffic inspection and anomaly verification.",
                "Metasploitable for safe, intentionally vulnerable lab targets.",
                "Nmap for network and service enumeration with attack-surface mapping."
        );
    }

    public List<ReportSection> getSecurityToolsCatalog() {
        return List.of(
                new ReportSection(
                        "1) Network Visibility and Detection",
                        "Use NDR platforms, IDS sensors, and packet analysis tooling to continuously observe east-west and north-south traffic. Prioritize encrypted-traffic metadata analysis, baseline normal behavior, and detect outliers such as beaconing, lateral movement patterns, and unusual protocol usage.",
                        "Technical reference",
                        "https://www.cisa.gov/cross-sector-cybersecurity-performance-goals"
                ),
                new ReportSection(
                        "2) Firewall and Segmentation Controls",
                        "Adopt next-generation firewalls, internal segmentation firewalls, and policy-as-code enforcement. Restrict trust zones, tightly control management-plane access, and review rule hygiene routinely to remove temporary or stale allows.",
                        "Technical reference",
                        "https://csrc.nist.gov/pubs/sp/800/41/r1/final"
                ),
                new ReportSection(
                        "3) SIEM and Centralized Logging",
                        "Aggregate network, host, application, identity, and cloud logs in a SIEM. Build correlation rules for suspicious source/destination pairs, impossible travel, authentication bursts, and traffic to known bad infrastructure.",
                        "Technical reference",
                        "https://csrc.nist.gov/pubs/sp/800/92/final"
                ),
                new ReportSection(
                        "4) SOAR and Automation",
                        "Use SOAR playbooks to automate triage steps: enrich alerts with asset context, isolate affected endpoints or VLANs, disable risky accounts, and create incident records with timeline fidelity.",
                        "Technical reference",
                        "https://www.nist.gov/cyberframework"
                ),
                new ReportSection(
                        "5) Vulnerability and Exposure Management",
                        "Run authenticated vulnerability scanning and external attack-surface discovery. Rank findings by exploitability, business criticality, and exposure path, then enforce remediation SLAs with executive reporting.",
                        "Technical reference",
                        "https://www.cisa.gov/resources-tools/resources/known-exploited-vulnerabilities-catalog"
                ),
                new ReportSection(
                        "6) Endpoint and Server Protection",
                        "Deploy EDR/XDR agents with behavioral detections, tamper protection, and rapid isolation actions. Integrate endpoint telemetry with network detections to confirm compromise scope quickly.",
                        "Technical reference",
                        "https://www.cisa.gov/eviction-strategies-tool/info-countering-detecting-malicious-network-activity"
                ),
                new ReportSection(
                        "7) Identity and Access Security",
                        "Protect identity providers with phishing-resistant MFA, conditional access, and risk-based authentication. Audit privileged activity continuously and rotate credentials with short-lived secrets where possible.",
                        "Technical reference",
                        "https://csrc.nist.gov/pubs/sp/800/63/b/upd2/final"
                ),
                new ReportSection(
                        "8) Threat Intelligence and Reputation Services",
                        "Ingest commercial and open-source threat intelligence feeds for malicious IPs, domains, and file indicators. Use confidence scoring and expiration policies to avoid stale or noisy blocks.",
                        "Technical reference",
                        "https://www.cisa.gov/resources-tools/resources/traffic-light-protocol-tlp-definitions-and-usage"
                ),
                new ReportSection(
                        "9) Asset Inventory and CMDB",
                        "Maintain near-real-time inventory of servers, endpoints, network devices, containers, and SaaS apps. Security monitoring is only effective when every observable event can be mapped to a known business owner and criticality level.",
                        "Technical reference",
                        "https://www.cisecurity.org/controls/inventory-and-control-of-enterprise-assets"
                ),
                new ReportSection(
                        "10) Cloud and Container Network Security",
                        "Apply cloud-native controls such as security groups, network ACLs, private endpoints, and runtime policy engines. Enforce least-privilege traffic between services and monitor control-plane API events for unauthorized changes.",
                        "Technical reference",
                        "https://docs.aws.amazon.com/whitepapers/latest/security-best-practices-vpc/security-best-practices-vpc.html"
                )
        );
    }

    public List<ReportSection> getFindings() {
        return List.of(
                new ReportSection(
                        "SQL Injection Risk",
                        "Input vectors were evaluated for unsafe query handling patterns that can expose or alter sensitive data when parameterization is missing.",
                        "Technical reference",
                        "https://cheatsheetseries.owasp.org/cheatsheets/SQL_Injection_Prevention_Cheat_Sheet.html"
                ),
                new ReportSection(
                        "Cross-Site Scripting (XSS)",
                        "Reflected and stored output paths were reviewed for missing output encoding and unsafe rendering that could allow script execution in browsers.",
                        "Technical reference",
                        "https://cheatsheetseries.owasp.org/cheatsheets/Cross_Site_Scripting_Prevention_Cheat_Sheet.html"
                ),
                new ReportSection(
                        "Insecure Authentication Flows",
                        "Authentication workflows were checked for weak password controls, poor session management, and missing defense-in-depth controls such as MFA and lockout policies.",
                        "Technical reference",
                        "https://cheatsheetseries.owasp.org/cheatsheets/Authentication_Cheat_Sheet.html"
                )
        );
    }

    public List<ReportSection> getMitigations() {
        return List.of(
                new ReportSection(
                        "Input Validation + Query Safety",
                        "Enforce allow-list validation, canonicalize input, and use parameterized queries or ORM-safe APIs to prevent injection attacks.",
                        "Implementation guide",
                        "https://cheatsheetseries.owasp.org/cheatsheets/Input_Validation_Cheat_Sheet.html"
                ),
                new ReportSection(
                        "Secure Authentication",
                        "Use adaptive password hashing, MFA for privileged roles, secure session cookies, token rotation, and strict login throttling.",
                        "Implementation guide",
                        "https://csrc.nist.gov/pubs/sp/800/63/b/upd2/final"
                ),
                new ReportSection(
                        "Access Control Hardening",
                        "Implement role-based authorization checks at route and service layers, deny by default, and validate object-level access for every request.",
                        "Implementation guide",
                        "https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html"
                )
        );
    }

    public List<ReportSection> getSystemSecurityPractices() {
        return List.of(
                new ReportSection(
                        "1) Harden the Application Layer",
                        "Adopt secure coding standards, run SAST/DAST in CI, apply CSP and security headers, and patch dependencies quickly with version pinning."
                ),
                new ReportSection(
                        "2) Protect Data",
                        "Encrypt sensitive data at rest and in transit, classify data by sensitivity, and store secrets in a managed vault instead of source code."
                ),
                new ReportSection(
                        "3) Strengthen Identity & Access",
                        "Use least privilege, short-lived credentials, periodic access reviews, and just-in-time elevation for administrative operations."
                ),
                new ReportSection(
                        "4) Secure the Infrastructure",
                        "Segment networks, close unused ports, enforce baseline hardening (CIS-style), and monitor host and container integrity continuously."
                ),
                new ReportSection(
                        "5) Monitor and Respond",
                        "Centralize logs to SIEM, detect anomalies with alerting rules, rehearse incident response playbooks, and keep immutable forensic records."
                ),
                new ReportSection(
                        "6) Governance and Compliance",
                        "Maintain risk registers, perform regular threat modeling, document responsible disclosure processes, and train teams on secure operations."
                )
        );
    }

    public List<ReportSection> getNetworkingDefenseGuide() {
        return List.of(
                new ReportSection(
                        "A) Network Architecture Baseline",
                        "Document every trust boundary, route path, and critical dependency. Define security zones (user, server, management, backup, partner) and enforce explicit allow rules between zones. Treat undocumented data flows as policy violations until validated.",
                        "Architecture reference",
                        "https://csrc.nist.gov/pubs/sp/800/207/final"
                ),
                new ReportSection(
                        "B) Zero Trust for Internal Traffic",
                        "Assume breach and require continuous verification for service-to-service communications. Use mutual TLS, workload identity, and strict authorization at each hop so one compromised node cannot transitively access everything else.",
                        "Architecture reference",
                        "https://www.cisa.gov/resources-tools/resources/zero-trust-maturity-model"
                ),
                new ReportSection(
                        "C) DDoS and Edge Resilience",
                        "Protect internet-facing assets with layered DDoS controls: upstream scrubbing, CDN shielding, rate limits, and autoscaling guardrails. Predefine failover triggers and communicate fallback behavior for customers and internal teams.",
                        "Resilience reference",
                        "https://www.cisa.gov/news-events/cybersecurity-advisories/aa23-320a"
                ),
                new ReportSection(
                        "D) DNS Security",
                        "Harden authoritative and recursive DNS using split-horizon design, DNSSEC where feasible, and strict logging. Alert on sudden spikes in failed lookups, dynamic DNS usage, and unusual query entropy that may indicate tunneling attempts.",
                        "DNS reference",
                        "https://www.cisa.gov/news-events/alerts/2023/08/09/protective-dns-enhancing-cyber-defense"
                ),
                new ReportSection(
                        "E) Email and Gateway Security",
                        "Use SPF, DKIM, and DMARC enforcement to reduce impersonation risk. Route email and web traffic through secure gateways with sandboxing, URL rewriting, and detonation for suspicious attachments and links.",
                        "Email security reference",
                        "https://www.cisa.gov/resources-tools/services/email-and-web-security"
                ),
                new ReportSection(
                        "F) Secure Remote Access",
                        "Require VPN or zero-trust network access with device posture checks, geolocation policies, and per-application segmentation. Disable legacy remote protocols unless strictly required and monitored with session recording.",
                        "Remote access reference",
                        "https://www.cisa.gov/resources-tools/resources/secure-cloud-business-applications-scuba-project"
                ),
                new ReportSection(
                        "G) East-West Monitoring",
                        "Most post-compromise movement happens internally. Monitor lateral authentication patterns, SMB/RDP/SSH anomalies, and sudden privilege expansion. Trigger automatic micro-segmentation responses when high-confidence abuse is detected.",
                        "Monitoring reference",
                        "https://attack.mitre.org/techniques/T1021/"
                ),
                new ReportSection(
                        "H) Patch and Configuration Drift Control",
                        "Track network device firmware, hypervisor versions, and OS patch baselines. Use configuration backup and drift detection to alert on unauthorized ACL, route, and security policy changes in near real time.",
                        "Hardening reference",
                        "https://www.cisecurity.org/cis-benchmarks"
                ),
                new ReportSection(
                        "I) Secrets and Key Management",
                        "Store certificates, API keys, and tokens in managed vault systems with automatic rotation. Expired or weak cryptography at the network edge creates silent failure points and must be monitored with certificate lifecycle alerts.",
                        "Key management reference",
                        "https://csrc.nist.gov/pubs/sp/800/57/pt1/r5/final"
                ),
                new ReportSection(
                        "J) Continuous Validation",
                        "Run regular control validation exercises, including purple-team style simulations in approved environments. Measure detection latency, response latency, and containment success, then update playbooks based on evidence.",
                        "Validation reference",
                        "https://www.cisa.gov/resources-tools/resources/cisa-cyber-assessments"
                ),
                new ReportSection(
                        "K) Backup Network Isolation",
                        "Backups must be isolated logically and operationally from production credentials. Use immutable snapshots and restricted restore paths so attackers cannot easily tamper with recovery data after gaining initial access.",
                        "Recovery reference",
                        "https://www.cisa.gov/stopransomware/ransomware-guide"
                ),
                new ReportSection(
                        "L) Business Continuity Integration",
                        "Align network defense with business continuity plans. Define recovery objectives for core services, map cyber scenarios to continuity actions, and rehearse executive decision-making during incident war-room simulations.",
                        "Continuity reference",
                        "https://www.nist.gov/itl/smallbusinesscyber/planning-guides"
                )
        );
    }

    public List<ReportSection> getRealtimeDefenseActions() {
        return List.of(
                new ReportSection(
                        "1) Detect",
                        "Use streaming telemetry and alert tiers to surface high-confidence events quickly. Include packet metadata, DNS activity, authentication events, and endpoint signals for multi-source confirmation.",
                        "Operations reference",
                        "https://csrc.nist.gov/pubs/sp/800/61/r2/final"
                ),
                new ReportSection(
                        "2) Triage",
                        "Validate whether the event is true positive by checking affected assets, user context, and known maintenance windows. Assign severity based on potential blast radius and business criticality.",
                        "Operations reference",
                        "https://www.first.org/epss/"
                ),
                new ReportSection(
                        "3) Contain",
                        "Apply the smallest safe containment first: host isolation, segment quarantine, account disablement, or temporary policy block. Avoid broad disruptions unless risk justifies immediate service impact.",
                        "Operations reference",
                        "https://www.cisa.gov/eviction-strategies-tool"
                ),
                new ReportSection(
                        "4) Eradicate",
                        "Remove persistence mechanisms, revoke compromised credentials, patch exploited weaknesses, and verify no residual malicious communications remain on monitored network paths.",
                        "Operations reference",
                        "https://www.cisa.gov/eviction-strategies-tool/info-countering-detecting-malicious-network-activity"
                ),
                new ReportSection(
                        "5) Recover",
                        "Restore services in phases with heightened monitoring. Validate integrity of systems and data before full production release and keep rollback options ready in case of reinfection indicators.",
                        "Operations reference",
                        "https://www.cisa.gov/stopransomware/ransomware-guide"
                ),
                new ReportSection(
                        "6) Improve",
                        "Perform post-incident review focused on what detection missed, what response slowed down, and what control failed. Convert lessons into specific engineering backlog items with clear owners and due dates.",
                        "Operations reference",
                        "https://www.nist.gov/cyberframework"
                )
        );
    }

    public String getEthicalNotice() {
        return "All testing activity is limited to authorized, safe environments and follows responsible disclosure, legal boundaries, and ethical security assessment practices.";
    }
}

