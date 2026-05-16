# Threat Analysis System

A deployable Spring Boot web application that presents a **Vulnerability Assessment & Threat Analysis System** in one interface.

## What This Includes

- Assessment tooling overview: **Wireshark**, **Metasploitable**, **Nmap**
- Critical findings summary: **SQL Injection**, **XSS**, **insecure authentication flows**
- Mitigation guidance: input validation, secure authentication, and access control hardening
- Practical hardening section: descriptive security strategy across application, data, identity, infrastructure, monitoring, and governance
- Extended networking security playbook: long-form defensive guidance (10-15 page equivalent)
- Broad security tools catalog: SIEM, SOAR, IDS/IPS, NDR, firewalling, EDR/XDR, vulnerability management, threat intelligence, cloud controls
- Live technical references under every major security card (tools, findings, mitigations, networking playbook, and real-time workflow)
- Ethical testing statement focused on safe and authorized environments

## Stack

- Java 17
- Spring Boot (Web + Thymeleaf)
- Gradle
- JUnit/MockMvc tests

## Run Locally

```powershell
./gradlew.bat clean test bootRun
```

Open: `http://localhost:8080`

## Build Artifact

```powershell
./gradlew.bat clean bootJar
```

Generated jar:

- `build/libs/ThreatAnalysisSystem-1.0-SNAPSHOT.jar`

## Docker Deployment

1. Build the image with Compose:

```powershell
docker compose build
```

2. Run container:

```powershell
docker compose up -d
```

If you prefer a direct Docker command:

```powershell
docker build -t threat-analysis-system:latest .
docker run -p 8080:8080 --name threat-analysis-app threat-analysis-system:latest
```

## Environment

- `PORT` (optional): defaults to `8080`

## Notes

This project is intentionally educational and descriptive. It documents security assessment and hardening practices and does not automate exploitation.

