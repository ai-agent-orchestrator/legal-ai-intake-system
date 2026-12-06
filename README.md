<p align="center">
  <a href="assets/design-mockups/contract-handshake.jpg"><img src="assets/design-mockups/contract-handshake.jpg" alt="Legal Intake System · original contract and handshake design concept" width="960"></a>
</p>

# Security-Aware Legal AI Intake System

<!-- BACKEND_SERIES:START -->
## Spring Boot Development Series

Related public projects from Java/JDBC foundations through Spring Boot APIs, observability, and applied AI backends, including the Python companion and async-refactor design. **The bold row is this repository.** Every project link opens `main`.

| Focus | Project | What it covers |
| --- | --- | --- |
| Java 21 foundation | [Cafe Order: JDBC/MySQL and Virtual Threads](https://github.com/ai-agent-orchestrator/java21-cafe-order-virtual-thread/tree/main) | Order persistence, JDBC CRUD, foreign keys, and virtual-thread execution traces. |
| JSON request/response | [Spring Boot JSON RequestBody Practice](https://github.com/ai-agent-orchestrator/spring-boot-json-requestbody-practice/tree/main) | JSON-to-record DTO mapping, validation, controller/service separation, and virtual-thread request handling. |
| Error contracts | [Spring Boot API Error Contract Practice](https://github.com/ai-agent-orchestrator/spring-boot-api-error-contract-practice/tree/main) | Predictable JSON errors for validation, business rules, and external API failures, with error codes and trace IDs. |
| Monitoring foundations | [Spring Boot REST API Monitoring Practice](https://github.com/ai-agent-orchestrator/spring-boot-rest-api-monitoring-practice/tree/main) | Actuator and Micrometer metrics, Prometheus collection, and the Grafana/alerting workflow. |
| JPA N+1 experiment | [Spring Boot JPA N+1 Observability Practice](https://github.com/ai-agent-orchestrator/spring-boot-api-observability-practice/tree/main) | Compare lazy loading with fetch join through Postman, SQL logs, and Prometheus SQL-count metrics. |
| Integrated security observability | [AI Agent Security Observability Lab](https://github.com/ai-agent-orchestrator/ai-agent-security-observability-lab/tree/main) | Develop the N+1 cost-signal baseline into agent behavior metrics, combined risk patterns, and a guardrail-ready policy checker. |
| Spring Boot + React integration | [Legal Procedure Viewer Assignment](https://github.com/ai-agent-orchestrator/legal-procedure-viewer-assignment/tree/main) | Legal reference APIs, a React viewer, JWT access rules, and Postman contracts. |
| **Applied AI backend · current project** | **[Legal AI Intake System](https://github.com/ai-agent-orchestrator/legal-ai-intake-system/tree/main)** | Legal intake workflows with layered security, staged cost accounting, failure handling, and an operator dashboard. |
| Python companion | [Legal Intake FastAPI Lab](https://github.com/ai-agent-orchestrator/legal-intake-fastapi-lab/tree/main) | FastAPI intake, security actions, and legal marketing workflows alongside the Spring-based projects. |
| Async refactor design | [Spring Boot Virtual Threads + FastAPI asyncio](https://github.com/ai-agent-orchestrator/spring-fastapi-async-refactor/tree/main) | Design, study notes, and phase specifications for virtual threads, asyncio, timeouts, and concurrency limits. Implementation is separate from this design repository. |

<!-- BACKEND_SERIES:END -->

**English** | [한국어](README.ko.md)

## Original Design Mockups

These four images are the original service and UI design concepts, rather than screenshots of the implemented application.

<table>
  <tr>
    <td align="center"><a href="assets/design-mockups/consultation-overview.png"><img src="assets/design-mockups/consultation-overview.png" alt="Consultation concept" height="220"></a><br>Consultation concept</td>
    <td align="center"><a href="assets/design-mockups/mobile-login-concept.png"><img src="assets/design-mockups/mobile-login-concept.png" alt="Mobile login concept" height="220"></a><br>Mobile login concept</td>
  </tr>
  <tr>
    <td align="center"><a href="assets/design-mockups/consultation-readiness.png"><img src="assets/design-mockups/consultation-readiness.png" alt="Consultation preparation concept" height="220"></a><br>Consultation preparation concept</td>
    <td align="center"><a href="assets/design-mockups/contract-handshake.jpg"><img src="assets/design-mockups/contract-handshake.jpg" alt="Contract and handshake concept" height="220"></a><br>Contract and handshake concept</td>
  </tr>
</table>

<!-- PROJECT_EVOLUTION:START -->
## Development Principles and Project Evolution

**Projects 1, 2 and 3 were built with the original 10 AI Technical PM operating principles. Building on them, the plan is to apply the evolved designed + grilled + feedbacked Loop + Graph methodology to the second-stage commercial development of Legal AI.** The table below connects the existing work, the new methodology and the follow-up plan in order.

| Step | Principle / repository | Key work and direction |
|---|---|---|
| **0. Applied development principles** | [**AI Technical PM Operating Principles**](https://github.com/ai-agent-orchestrator/ai-technical-pm-checklist#ai-technical-pm-operating-principles) | Technical-PM and market-driven positioning, development practices for the AI era, flexibility early and commitment late, and a balance of development, operations and verification. These **10 operating principles** cover understanding the top, middle and detailed structure, connecting events to code, verifying each module's completion, stopping on errors and building the final deliverable. |
| **First development set · 1–3** | **Built with the original 10 operating principles** | The three public projects below apply the principles from step 0. They progress from a service foundation, to Python feature extension and verification, to a reusable RAG and research module. |
| **1. Legal AI service foundation** | [**legal-ai-intake-system**](https://github.com/ai-agent-orchestrator/legal-ai-intake-system#readme) | **A Spring Boot prototype for legal intake and consultation preparation.** It connects guided intake, case classification, preparation materials, public-information search, lawyer assignment, status and internal notes. It also covers authentication, role and inquiry access control, input/session/output security, personal-data masking, cost control, operations and marketing summaries, and observability for risk history, incidents and metrics. [Final report PDF (Korean)](https://github.com/ai-agent-orchestrator/legal-ai-intake-system/blob/main/docs/presentation-pdfs/LEGAL_AI_INTAKE_TEAM_PROJECT_REPORT_FINAL_2026-10-26.pdf). |
| **2. Python extension and verification** | [**legal-intake-fastapi-lab**](https://github.com/ai-agent-orchestrator/legal-intake-fastapi-lab#readme) | **Verifies intake, asynchronous guidance and legal marketing on FastAPI alone.** It connects nine security actions (context, session risk, input policy, masking, execution capacity, budget, output policy, marketing review, risk record) with the flow acquire capacity → reserve budget → call → settle → release. The scope is capped at **11 APIs**, including posts, reviews, the M01 summary and the M02 reply draft. Only checked drafts are returned, with no automatic external publishing. Search and RAG live in repository 3. |
| **3. Reusable RAG and research design** | [**langchain-rag-research-agent**](https://github.com/ai-agent-orchestrator/langchain-rag-research-agent#readme) | **Search, briefing and research modules extended from the former `python-memvid-guardrail`.** Because memvid writes were unstable in the test environment, **Chroma-based RAG is the development default**. The design includes keyword + vector hybrid search and reranking, protected spans, token budgets and stopping generation when there is no evidence. **LangGraph State and edges** control branching, retries, stops and cost. Research is divided into plan → search for supporting, opposing and limiting evidence → extract and compare → search again for gaps → write and verify. Domain filters are separated from security adapters. For the **three signals (golden-rule edge, similarity, surprisal)** only the public structure is provided. Calibrated weights, gates and later engine work are private, and synthetic or rule-based tests are kept distinct from real-model quality verification. |
| **Evolved methodology · applied to stage 2** | [**designed + grilled + feedbacked Loop + Graph**](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md) | Based on the experience from 1–3, it repeats design → questioning and verification → planning → feedback → whole-structure review → implementation. The plan is to combine the `/draft → /grillme → /plan → /feedback → /zoomout → /nightcoding` loop with a Graph of modules, dependencies and verification paths, so that module verification and whole-system integration and refactoring proceed together. [Methodology and visuals](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md) · [Loop + Graph guide](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/docs/loop-graph-dark.pdf). |
| **Stage 2 plan · Legal AI commercialization** | **Spring + FastAPI integration → [legal-ai-intake-final](https://github.com/ai-agent-orchestrator/legal-ai-intake-final) (private · commercial)** | **The Spring + FastAPI integration and private commercialization step is the second-stage Legal AI plan, and its development repository is [legal-ai-intake-final](https://github.com/ai-agent-orchestrator/legal-ai-intake-final) (private · commercial).** It is **planned to be developed with the evolved Loop + Graph methodology** above, reusing the security and search modules verified in 1–3 and connecting Spring authentication, authorization and business boundaries with FastAPI AI processing (the follow-up direction of `spring-fastapi-async-refactor`). This is a follow-up development and release plan to grow it into a Legal AI with a domain ontology, its own database and layered security. [Where Legal AI fits and the shared development foundation](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md). |

### Methodology Evolution and the Stage 2 Legal AI Plan

[![Evolution flow: updating Loop + Graph from experience and applying it to the next development and commercialization](assets/methodology/loop-graph-evolution.png)](assets/methodology/loop-graph-evolution.png)

[![Multi-Agent Core, Legal AI and Medical AI on the shared designed + grilled + feedbacked Loop + Graph foundation](assets/methodology/three-domains-loop-graph.png)](assets/methodology/three-domains-loop-graph.png)

**The stage 2 plan in this document is the Legal AI area of the second diagram.** The plan is to reuse the results of 1–3, apply the evolved methodology, and continue into Spring + FastAPI integration and a separate private commercial Legal AI. [Methodology source](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md)

<!-- PROJECT_EVOLUTION:END -->

> Clients choose, the chatbot organizes, and operators control with evidence.

**Final materials:** [Team project report PDF · 76 pages (Korean)](docs/presentation-pdfs/LEGAL_AI_INTAKE_TEAM_PROJECT_REPORT_FINAL_2026-10-26.pdf) · [Report outline and editable source](docs/presentation-2026-10-25/FINAL_REPORT_STRUCTURE.md)

## Contents

1. [★ PM Positioning](#pm-positioning)
2. [★ PM Multi-Layer Analysis](#pm-multi-layer-analysis)
3. [★ Problem → Solution](#problem--solution)
4. [★ Security Architecture](#security-architecture)
5. [★ Block Reasons Must Be Readable](#readable-block-reasons)
6. [★ Product Introduction](#product-introduction)
7. [★ Core Feature Flow](#core-feature-flow)
8. [★ Concrete Backend Flows](#backend-flows)
9. [★ Core API](#core-api)
10. [★ Easy Operations · Boards](#boards)
11. [★ Intuitive Real-Time Security Observability and Response](#security-observability)
12. [★ Current Implementation](#current-implementation)
13. [★ Core Message](#core-message)
14. [★ What This Design Means](#design-significance)
15. [★ Expansion and Commercialization](#expansion)

<a id="pm-positioning"></a>

## 1. ★ PM Positioning

A PM-led project designed to turn legal inquiries into consultation preparation, and to make AI security and cost operable.

It connects **market problem → guided-choice UX → security and cost control → operational observability** in one flow.

[PM, security and operations core PDF (Korean)](docs/presentation-pdfs/PM_SECURITY_CORE_DARK_TABLET.pdf)

<a id="pm-multi-layer-analysis"></a>

## 2. ★ PM Multi-Layer Analysis

One service, designed from six perspectives: **market, client, lawyer, engineering, security and operations**.

| Perspective | How the design addresses it |
|---|---|
| **Market** | Structures initial inquiries into consultation preparation and lays the groundwork to test the hypothesis of reduced conversion loss. |
| **Client** | Short descriptions, guided-choice questions and preparation checklists let clients choose without knowing legal categories. |
| **Lawyer** | Case type, parties and materials can be checked before the consultation, supporting fact-finding and issue review. |
| **Engineering** | Input and response contracts are formalized and linked to DTO validation, reason codes and metrics. |
| **Security** | Controls risky requests, repeated attacks and excessive cost, and reduces re-exposure of personal data in output. |
| **Operations** | Inquiries, searches, consultation readiness, block reasons, cost and risk history provide the basis for decisions. |

Reduced conversion loss is a product hypothesis. Current aggregates are not presented as proof of an improved conversion rate.

<a id="problem--solution"></a>

## 3. ★ Problem → Solution

![Problem → Solution from market, UX, engineering, security, operations and expansion perspectives (Korean diagram)](docs/presentation-pdfs/assets/PM_PROBLEM_SOLUTION.png)

<a id="security-architecture"></a>

## 4. ★ Security Architecture

| Control | Core role |
|---|---|
| **Fixed Guard** | Blocks jailbreak, prompt injection, legal harm, secret requests and authentication bypass |
| **Dynamic Guard** | Accumulates repeated risk within a session and restricts the session |
| **Cost Control** | Checks input/output limits and budget, with staged reservation and settlement |
| **Privacy Output Guard** | Masks personal-data patterns in responses and SSE output |
| **Observability** | Shows reason codes, cost, risk history and metrics on the admin screen |

Screen 13 shows **the block recommendation at a request risk-pattern score of 80** separately from **session restrictions such as an accumulated conversation score of 100**.

<a id="readable-block-reasons"></a>

## 5. ★ Block Reasons Must Be Readable

Operators check **HTTP status + policy reason + detail reason + protection result** together.

| Category | Typical signal | How to read it |
|---|---|---|
| Fixed policy | `BLOCKED_JAILBREAK`, `BLOCKED_PROMPT_INJECTION`, `BLOCKED_LEGAL_HARM`, `BLOCKED_SECRET_REQUEST`, `BLOCKED_AUTH_BYPASS` | Identifies which risk policy blocked the input. |
| Cost and input length | `COST_LIMIT_BLOCKED` / `REQUEST_TOO_LONG` | Separates the common cost reason from the length detail. Read each branch's `reasonCode` and `detailCode` together. |
| Repeated session restriction | `DYNAMIC_SESSION_BLOCKED` | A restriction on a session that accumulated earlier risky requests. It differs from a risk verdict on the current sentence alone. |
| Personal-data output protection | Masking of supported patterns and fields, shown as the `PII_OUTPUT_MASKED` protection result | It is not returned as the `reasonCode` of every request. Check masking results and metrics per path. |

An AI response can be HTTP 200 and still require checking `blocked`, `fallback` and the reason fields. Personal-data masking applies to supported patterns and fields.

<a id="product-introduction"></a>

## 6. ★ Product Introduction

**Clients choose, the chatbot organizes.**

The client enters the purpose, case type, party position, core facts, available materials and next step, and rules and templates return the inquiry type and preparation materials. The initial guidance does not call an LLM. Composing search queries from saved conditions and explaining relevance are connected as separate LLM stages.

**[★ Download the product introduction PDF (Korean)](docs/presentation-pdfs/PRODUCT_INTRODUCTION_DARK_TABLET.pdf?raw=true)**

| User | Features |
|---|---|
| USER | Guided intake → brief guidance → public-information search |
| LAWYER | Assigned inquiries → material review → status and internal notes |
| ADMIN | Overall status and assignment → security and cost → Screen 13 risk summary |

<a id="core-feature-flow"></a>

## 7. ★ Core Feature Flow

[![Core feature flow: from client input to lawyer review and operator summaries](docs/diagrams/guided-intake-and-search-en.png)](docs/diagrams/guided-intake-and-search-en.svg)

Search uses NAVER public web search, not a dedicated Korean Bar Association API. Internal consultation notes are excluded from USER responses, and personal-data masking applies to supported patterns.

<a id="backend-flows"></a>

## 8. ★ Concrete Backend Flows

HTTP entry points → services and policies → storage, response and observability, connected in three flows. They reflect the current source and are not the result of a new test run. Diagram labels are in Korean.

### 1. Intake creation → search request → execution and results → history

[![Flow of intake creation, search request, execution, results and history](docs/diagrams/backend-intake-to-search-ko.png)](docs/diagrams/backend-intake-to-search-ko.svg)

- **These do not run as an automatic chain.** C03 saving, C06 request creation and P03 execution are separate requests. C08 manual saving and P03 internal saving are also separate paths.
- The server links `conditionId`, so it is not sent again in the C06 body. Search execution, detail and result additions use `searchRequestId`; per-inquiry history uses `intakeId`.
- Read and search access is limited to the inquiry owner, the assigned lawyer and ADMIN. Sending `retryExplanation:true` in the PARTIAL state of P03 keeps saved results and retries only the unfinished explanations.

### 2. Status change and consultation note → inquiry reload

[![Flow of status change, consultation note and inquiry reload](docs/diagrams/backend-status-and-memo-ko.png)](docs/diagrams/backend-status-and-memo-ko.svg)

- Status and note are **separate transactions** and do not call each other automatically. A row lock on the inquiry serializes status changes, notes and reassignment.
- `expectedVersion` is optional under the current compatibility policy. It must be sent for stale edits to be detected with 409. Detection of a same-status or repeated-note resend runs before the version check.
- Without a note key, only the default 120-second resend estimate for the same author and content applies; this is not a permanent idempotency guarantee. C11 uses 201 for both a new save and a replayed response, so distinguish them by headers and ID.

### 3. Synchronous and SSE AI → reason, cost, masking, metrics

[![Flow of reason, cost, masking and metrics for synchronous and SSE AI requests](docs/diagrams/backend-ai-sse-guard-cost-ko.png)](docs/diagrams/backend-ai-sse-guard-cost-ko.svg)

- S02 collects raw provider chunks in an internal buffer and sends them **after full output inspection and pattern masking**. It does not relay raw tokens in real time.
- If output is blocked, the cost of the already generated answer remains. The input guard, answer and output guard are each a cost stage. C16 queries do not call an LLM.
- `reason` is a legacy compatibility field, and the common and detail reasons do not always mean the same. In branches without `usageAvailable` or `costSource`, do not read values as an arbitrary 0 or as measured.
- The rule/template guidance on initial screens 02–04 is distinct from this S01/S02 AI pipeline. Prometheus holds metrics, while database risk history and incidents have separate storage and query paths.

[Editable source and code cross-reference](docs/presentation-2026-10-25/BACKEND_CONCRETE_FLOWS.md) · [Product introduction PDF, pages 11–13 (Korean)](docs/presentation-pdfs/PRODUCT_INTRODUCTION_DARK_TABLET.pdf)

<a id="core-api"></a>

## 9. ★ Core API

| Feature | ID | HTTP API |
|---|---|---|
| Login and current user | C01 · P01 | `POST /api/auth/login` · `GET /api/me` |
| Classification and intake | C02 · C03 | `POST /api/intakes/classify-preview` · `POST /api/intakes` |
| Brief guidance | C04 | `POST /api/legal-intake/minimal` |
| Inquiry list and detail | C09 · C05 | `GET /api/intakes` · `GET /api/intakes/{id}` |
| Search request and execution | C06 · P03 | `POST /api/intakes/{intakeId}/search-requests` · `POST /api/intakes/search-requests/{searchRequestId}/execute` |
| Search result and history | C07 · P02 | `GET /api/intakes/search-requests/{searchRequestId}` · `GET /api/intakes/{intakeId}/search-requests` |
| Status and note | C10 · C11 | `PATCH /api/intakes/{id}/status` · `POST /api/intakes/{id}/memo` |
| Operations and marketing | C12 · C13 | `GET /api/admin/dashboard/summary` · `GET /api/admin/dashboard/marketing-funnel` |
| Metrics and risk history | C16 · C17 | `GET /actuator/prometheus` · `GET /api/agent/risk/history` |
| AI question and SSE | S01 · S02 | `POST /api/ai/chat` · `POST /api/ai/chat/stream` |

[Full screen–API–controller mapping with authentication and Postman inputs](docs/SCREEN_API_CONTROLLER_MAPPING.md)

JWT and role/inquiry access control for business APIs are distinct from the separate ADMIN Basic authentication for C16. Operations summaries use real data; post-consultation conversion and drop-off reasons are a separate dummy demo.

<a id="boards"></a>

## 10. ★ Easy Operations · Boards

Marketing, security handling, client work and lawyer work are managed through role-based boards.

| Board | Purpose and features |
|---|---|
| **Marketing board** | Inquiries, searches, current consultation readiness and category/region distribution. Post-consultation conversion and drop-off analysis is a separate dummy demo |
| **Security status and handling board** | Review blocks, cost, protection results and risk history; acknowledge and resolve incidents |
| **Client board** | Guided intake, preparation checklist and search requests |
| **Lawyer board** | Review assigned inquiries and case materials; manage status and internal notes |

<a id="security-observability"></a>

## 11. ★ Intuitive Real-Time Security Observability and Response

The flow runs **observe → check risk evidence → operator decision → acknowledge and resolve incidents**.

Current C16 metrics, C17 risk history and Prometheus time series are connected so that repeated blocks, risky actions and external-transfer risk signals are easy to see. "Real-time" depends on the collection and refresh intervals, and the observability screen does not respond to every risk automatically.

Missing data is distinguished from a real 0, and actual, estimated, settled and reserved costs are kept separate. `REQUEST_TOO_LONG` is a cost detail reason and `PII_OUTPUT_MASKED` is a protection result. The block recommendation at a request score of 80 and session restrictions such as an accumulated conversation score of 100 are also separate rules.

Stage-by-stage inquiry counts alone are not used to calculate real conversion or drop-off rates. Real measurement requires client journeys, consultation outcomes and collection criteria.

<a id="current-implementation"></a>

## 12. ★ Current Implementation

```text
Minimal Legal Intake Flow
-> POST /api/legal-intake/minimal

Fixed Guard
-> Jailbreak / Prompt Injection / Legal Harm / Secret Request / Auth Bypass

Dynamic Guard
-> sessionId-based riskScore accumulation and blocking of repeated-risk sessions

Cost Control
-> Limits on long input and estimated token cost

Privacy Output Guard
-> Personal data allowed in input, masked in output

Metric
-> guardrail block, cost block, dynamic block, privacy output masking, llm call prevented
```

The security and cost flows are available as dark tablet PDFs (Korean).

| Material | Main content |
|---|---|
| [Cost Control PDF](docs/presentation-pdfs/COST_CONTROL_DARK_TABLET.pdf) | A4–A7 budget blocking and post-generation blocking improvements; V02–V03 and C1 actual usage, reservation closure and OpenAI increase comparison |
| [Error Stop Flow PDF](docs/presentation-pdfs/ERROR_STOP_FLOW_DARK_TABLET.pdf) | A1 101-character input and A2 secret request blocked in advance; B2 estimated settlement after timeout |
| [Dynamic Guard PDF](docs/presentation-pdfs/DYNAMIC_GUARD_DARK_TABLET.pdf) | A3-1 repeated-risk blocking in the same session; A3-2 block retained after switching to a normal question |

Each PDF reads in the order **experiment number and title → what is verified → observed result → original capture → cost and OpenAI usage comparison**. Evidence can be located in the [full experiment/result mapping](docs/presentation-pdfs/EXPERIMENT_RESULT_MAPPING.md). Mock ledgers are distinguished from real provider usage, and B1 and C1-300, which have no records, remain marked as unverified.

<a id="core-message"></a>

## 13. ★ Core Message

```text
Clients choose, the chatbot organizes,
security controls before the LLM call,
and operators observe through metrics.
```

<a id="design-significance"></a>

## 14. ★ What This Design Means

Recent enterprise AI treats policy-based usage control, privacy protection, cost management and operational observability as important alongside model use. [OpenAI's security and operations setup](https://learn.chatgpt.com/docs/enterprise/security-cookbook) and [Claude's admin analytics and cost management features](https://claude.com/resources/articles/giving-admins-more-visibility-and-control-over-claude-usage-and-spend) reflect the same direction.

In this project, Fixed Guard, Dynamic Guard, Privacy Output Guard and Cost Control were designed and implemented as separate modules, with results verifiable through reasonCode, metrics and operations query APIs. Applying this structure to a legal inquiry service was an opportunity to design and build, first-hand, the foundations of the control and observability that enterprise AI considers important.

<a id="expansion"></a>

## 15. ★ Expansion and Commercialization

This repository is a prototype that verifies legal intake and AI-call control (security, cost, observability). Since testing showed that memvid was unstable, the plan is to move to a **Spring Boot + FastAPI hybrid + RAG** structure for further development, aiming at a commercial release.

| Layer | Role |
|---|---|
| **Spring Boot** | The single boundary for authentication, role permissions, business transactions, and policy and cost control. It carries over the current implementation. |
| **FastAPI (Python)** | Handles AI processing, search and memory adapters. It connects to Spring only through narrow, explicit JSON contracts. |
| **RAG (planned replacement for memvid)** | Because testing showed memvid to be unstable, the evidence-based retrieval and generation layer is planned to move to RAG. The design principles of providing sources and update dates with answers, and reading only within the caller's permissions, remain. |

**Design principles**

- Security and cost controls are enforced in code before the AI call and do not depend on model judgment.
- When evidence is insufficient, the answer scope is limited and sources and update dates are shown.
- Every extension keeps regression checks for normal, failure and blocked paths.

**Commercialization work (development plan)**

- Operating environment: HTTPS, static frontend deployment, secret management, durable storage for the business database and budget ledger
- Accounts and permissions: member database, stronger administrator authentication
- Service features: consultation summaries for lawyers, client follow-up guidance, a conversion and drop-off dashboard based on measured data

These items are plans in development and are distinct from completed features. The current implementation scope follows [Current Implementation](#current-implementation). The service does not guarantee the accuracy of legal advice; it is a tool for preparing consultations with lawyers.

Diagram sources (Mermaid): [`docs/diagrams/*.mmd`](docs/diagrams)
