# Security-Aware Legal AI Intake System

<!-- PROJECT_EVOLUTION:START -->
## 적용 개발 원칙과 프로젝트 발전 순서

**기존 10가지 AI Technical PM 운영 원칙으로 개발한 1·2·3 프로젝트를 기반으로, 진화한 designed + grilled + feedbacked Loop + Graph 방법론을 적용해 Legal AI 2차 상업화 개발을 진행할 계획입니다.** 기존 개발 결과물과 새로운 방법론·후속 개발안을 아래 순서로 연결합니다.

| 순서 | 원칙·저장소 | 핵심 개발 내용과 발전 방향 |
|---|---|---|
| **0. 적용 개발 원칙** | [**AI Technical PM Operating Principles**](https://github.com/ai-agent-orchestrator/ai-technical-pm-checklist#ai-technical-pm-operating-principles) | 기술 PM·시장 중심 포지셔닝, AI 시대 개발 방식, 초반 유연·후반 확정, 개발·운영·검증의 균형을 적용합니다. 전체·중간·세부 구조를 이해하고, 이벤트를 코드에 연결하며, 모듈별 완료 검증·오류 시 중단·최종 산출물 구축까지 이어지는 **10가지 운영 원칙**입니다. |
| **1차 개발 묶음 · 1~3** | **기존 10가지 운영 원칙 적용** | 아래 세 공개 프로젝트는 0번 운영 원칙을 적용해 개발한 결과물입니다. 서비스 기반 구축 → Python 기능 확장·검증 → 재사용 RAG·리서치 모듈로 이어집니다. |
| **1. 법률 AI 서비스 기반** | [**legal-ai-intake-system**](https://github.com/ai-agent-orchestrator/legal-ai-intake-system#readme) | **Spring Boot 기반 법률 접수·상담 준비 프로토타입.** 선택형 접수·사건 분류·준비 자료·공개 정보 검색, 변호사 배정·상태·내부 메모를 연결했습니다. 인증·역할/문의 접근 권한, 입력·세션·출력 보안, 개인정보 마스킹·비용 통제, 운영·마케팅 집계와 위험 이력·Incident·지표 관측을 함께 정리했습니다. [최종 보고서 PDF](https://github.com/ai-agent-orchestrator/legal-ai-intake-system/blob/main/docs/presentation-pdfs/LEGAL_AI_INTAKE_TEAM_PROJECT_REPORT_FINAL_2026-10-26.pdf). |
| **2. Python 기능 확장·검증** | [**legal-intake-fastapi-lab**](https://github.com/ai-agent-orchestrator/legal-intake-fastapi-lab#readme) | **FastAPI 단독에서 접수·비동기 안내·법률 마케팅을 검증.** 보안 action 9개(문맥·세션 위험·입력 정책·마스킹·실행 용량·예산·출력 정책·마케팅 검토·위험 기록), 용량 확보→예산 예약→호출→정산→반환을 연결했습니다. 게시글·후기·M01 요약·M02 답변 초안까지 **11개 API**로 제한하며, 검사한 초안만 제공하고 자동 외부 게시하지 않습니다. 검색·RAG는 3번 저장소로 분리합니다. |
| **3. 재사용 RAG·리서치 설계** | [**langchain-rag-research-agent**](https://github.com/ai-agent-orchestrator/langchain-rag-research-agent#readme) | **구 `python-memvid-guardrail`에서 확장한 검색·브리프·리서치 모듈.** memvid는 테스트 환경에서 쓰기가 불안정해 **Chroma 기반 RAG를 개발 기본값**으로 확정했습니다. 키워드+벡터 하이브리드 검색·리랭킹, 보호 구간·토큰 예산·근거 없으면 생성 중단을 설계했습니다. **LangGraph State·엣지**가 분기·재시도·중단·비용을 통제하고, 리서치는 계획→찬성·반대·한계 검색→추출·비교→누락 재검색→작성·검증으로 분업합니다. 도메인 필터와 보안 어댑터를 분리하고, **골든룰 엣지·유사도·놀람도 세 신호**는 공개 구조만 제공합니다. 보정 가중치·게이트와 후속 엔진 개발은 비공개이며, 합성·규칙 기반 시험과 실제 모델 품질 검증은 구분합니다. |
| **방법론 진화 · 2차 개발에 적용** | [**designed + grilled + feedbacked Loop + Graph**](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md) | 1~3의 개발 경험을 바탕으로 설계→질문·검증→계획→피드백→전체 구조 재검토→구현을 반복합니다. `/draft → /grillme → /plan → /feedback → /zoomout → /nightcoding` 루프와 모듈·의존 관계·검증 경로를 연결한 Graph로 모듈 검증과 전체 통합·리팩토링을 함께 수행할 계획입니다. [방법론 소개·시각 자료](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md) · [Loop + Graph 가이드](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/docs/loop-graph-dark.pdf). |
| **2차 개발안 · Legal AI 상업화** | **Spring + FastAPI 통합 → [legal-ai-intake-final](https://github.com/ai-agent-orchestrator/legal-ai-intake-final) (비공개 · 상업화)** | **Spring + FastAPI 통합·비공개 상용화 단계는 Legal AI 2차 개발안에 해당하며, 실제 개발 저장소는 [legal-ai-intake-final](https://github.com/ai-agent-orchestrator/legal-ai-intake-final) (비공개 · 상업화)입니다.** 위의 진화한 **Loop + Graph 방법론을 적용해 개발할 계획**이며, 1~3에서 검증한 보안·검색 모듈을 재사용해 Spring 인증·인가·업무 경계와 FastAPI AI 처리를 연결합니다(`spring-fastapi-async-refactor` 후속 방향). 도메인 온톨로지·자체 DB·다층 보안을 갖춘 Legal AI로 발전시키는 후속 개발·출시 계획입니다. [Legal AI의 위치와 공통 개발 기반](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md). |

### 방법론의 진화와 Legal AI 2차 개발안

[![경험을 기반으로 Loop + Graph를 갱신하며 다음 개발·상업화에 적용하는 발전 흐름](assets/methodology/loop-graph-evolution.png)](assets/methodology/loop-graph-evolution.png)

[![designed + grilled + feedbacked Loop + Graph를 공통 기반으로 하는 Multi-Agent Core·Legal AI·Medical AI](assets/methodology/three-domains-loop-graph.png)](assets/methodology/three-domains-loop-graph.png)

**이 문서의 2차 개발안은 두 번째 그림의 Legal AI 영역입니다.** 기존 1~3의 결과물을 재사용하고, 진화한 방법론을 적용해 Spring + FastAPI 통합과 별도 비공개 Legal AI 상업화 개발로 이어갈 계획입니다. [방법론 원문](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md)

<!-- PROJECT_EVOLUTION:END -->

[한국어](README.md) | **English**

> Connecting AI is straightforward. Engineering a backend that stops on failure and accounts for cost is the harder part. That is the focus of this project.

**A security-focused AI backend for legal intake, with staged cost accounting and an operator dashboard.**

Legal intake is the application domain. The central engineering work is the backbone around AI calls: policy enforcement, repeated-risk handling, budget reservation and settlement, output privacy, and operational visibility.

## At a Glance

| Area | What this project demonstrates |
|---|---|
| Product thinking | Translate an intake problem into structured UX, backend policies, and operational evidence |
| Security | Fixed input rules, session-based risk accumulation, input/output guardrail integration, and supported-pattern output masking |
| Cost control | Reserve before paid stages, settle reported or estimated usage, and release unused reservations |
| Reliability | Stop downstream processing on rejection; handle retries, stale writes, cancellation, and partial search results |
| Operations | Role-based workspaces, reason codes, incident review, cost metrics, and risk time series |
| Stack | Java 21, Spring Boot, Spring Security, JPA, React, Micrometer, and Prometheus |
| Direction | Moving to a Spring Boot + FastAPI hybrid with RAG after memvid testing showed instability; commercial release planned |

This is a prototype with documented experiments and limitations. It does not claim production readiness, legal-advice accuracy, or a provider-enforced spending ceiling.

## PM Positioning

The design connects **market problem → user experience → backend policy → verification → operational visibility**.

Small legal practices can receive inquiries that are difficult to structure before a consultation. Clients may not know legal terminology; lawyers need facts and documents; operators need to understand failures, risk, and spending.

| Perspective | Design response |
|---|---|
| Market | Structure initial inquiries into consultation preparation; conversion improvement remains a product hypothesis |
| Client | Guided choices, short descriptions, and preparation checklists |
| Lawyer | Review assigned inquiries, available materials, status, and internal notes |
| Engineering | Explicit request/response contracts, DTO validation, access rules, and traceable processing paths |
| Security | Separate current-input policy checks, repeated-risk controls, budget decisions, and output privacy |
| Operations | Explain decisions through reasons, metrics, history, and incident actions |

The portfolio emphasis is the ability to turn a product problem into an architecture whose behavior can be explained and tested, including its failure paths.

[PM, security, and operations brief — Korean PDF](docs/presentation-pdfs/PM_SECURITY_CORE_DARK_TABLET.pdf)

## Security and Cost Backbone

[![AI chat pipeline: guards, staged cost accounting, masking, and metrics](docs/diagrams/ai-security-cost-backbone-en.png)](docs/diagrams/ai-security-cost-backbone-en.svg)

This diagram describes the AI chat pipeline. Classification, reference queries, intake storage, and external-search stages have their own processing paths; they do not all execute the full chat pipeline.

| Control | Responsibility |
|---|---|
| Fixed Guard | Detect configured jailbreak, prompt-injection, legal-harm, secret-request, and authentication-bypass patterns |
| Dynamic Guard | Accumulate repeated risk within a session and restrict the session at configured thresholds |
| Cost Control | Check limits and account for input inspection, answer generation, output inspection, search-query generation, and search explanation |
| Input/output guardrails | Integrate external inspection before and after generation; actual behavior depends on the configured provider |
| Privacy Output Guard | Mask supported personal-data patterns before returning protected output |
| Observability | Expose decisions, cost states, risk history, and incidents for operator review |

**Two risk tracks remain distinct:** the request-pattern score of 80 supports a block recommendation; the conversation-level accumulated score of 100 is a separate session-restriction rule. A dashboard recommendation does not imply automatic enforcement by every endpoint.

### Cost and failure semantics

| Situation | Accounting behavior |
|---|---|
| Successful generation | Settle using reported usage when available |
| Output rejected after generation | Account for generation already performed |
| Provider call dispatched, usage unavailable | Use the documented estimated-accounting path |
| Reserved stage never started | Release its reservation |
| SSE cancellation or overlapping callbacks | Finalize a reservation once; avoid duplicate settlement/release |

Guardrail calls are part of the cost model, not a free step outside the ledger. Application estimates must match the selected model and provider pricing. In-memory budgets are not a durable, distributed billing system and do not replace provider-side controls.

SSE buffers the generated answer for inspection and masking before emitting checked output. It does not forward raw provider tokens directly to the browser.

### Read the reason, not only the HTTP status

| Signal | Interpretation |
|---|---|
| `BLOCKED_JAILBREAK`, `BLOCKED_PROMPT_INJECTION`, `BLOCKED_LEGAL_HARM` | A configured input policy rejected the request |
| `BLOCKED_SECRET_REQUEST`, `BLOCKED_AUTH_BYPASS` | Secret extraction or authentication-bypass pattern detected |
| `COST_LIMIT_BLOCKED` / `REQUEST_TOO_LONG` | Common cost reason versus input-length detail; inspect branch-specific fields |
| `DYNAMIC_SESSION_BLOCKED` | An accumulated session restriction, not just a label for the latest message |
| `PII_OUTPUT_MASKED` | A protection-result label; not a universal response reason code |

An HTTP 200 AI response can still represent a blocked or fallback result. Inspect the response fields and reason details. Privacy protection covers supported patterns and fields, not every possible form of personal data.

## Verification and Evidence

The reports connect **experiment ID → purpose → observed result → original capture → accounting/provider evidence**.

| Evidence | What to look for |
|---|---|
| [Cost Control PDF](docs/presentation-pdfs/COST_CONTROL_DARK_TABLET.pdf) | A4–A7 budget rejection and cross-stage accounting; V02–V03/C1 usage, reservation finalization, and provider-usage comparison |
| [Error Stop Flow PDF](docs/presentation-pdfs/ERROR_STOP_FLOW_DARK_TABLET.pdf) | A1 input-length rejection, A2 secret-request rejection, and B2 timeout accounting |
| [Dynamic Guard PDF](docs/presentation-pdfs/DYNAMIC_GUARD_DARK_TABLET.pdf) | A3-1 repeated-risk restriction and A3-2 restriction retained after switching to a benign question |
| [Experiment/result mapping](docs/presentation-pdfs/EXPERIMENT_RESULT_MAPPING.md) | Trace individual claims to their recorded evidence and verification scope |

Mock-provider experiments, internal cost estimates, and real paid-provider observations are separate categories. These documents record particular runs; they are not evidence that every current deployment or provider configuration has passed the same tests. The Korean evidence index identifies unverified cases.

## Product: Guided Intake and Lawyer Search

**Clients choose. The system organizes. Lawyers review. Operators observe.**

The client provides purpose, case category, party position, core facts, available materials, and the desired next step. Initial classification and preparation guidance use rules/templates, without an LLM call. LLM-based search-query generation and result explanations are separate stages.

[![Guided intake to lawyer search, review, and operator summaries](docs/diagrams/guided-intake-and-search-en.png)](docs/diagrams/guided-intake-and-search-en.svg)

Creation, search-request creation, and search execution are separate API calls. The implementation includes NAVER public-web search targeting the Korean Bar Association domain plus general web results; this is not a dedicated Bar Association API. Provider-specific demo bridges and real-call observations depend on the chosen runtime configuration. Search results are references for review, not verified endorsements or guaranteed lawyer recommendations.

[Product introduction — Korean PDF](docs/presentation-pdfs/PRODUCT_INTRODUCTION_DARK_TABLET.pdf)

### Roles and workspaces

| Role | Workspace |
|---|---|
| USER | Own intake, preparation guidance, and search requests |
| LAWYER | Assigned inquiries, materials, status changes, and internal consultation notes |
| ADMIN | Cross-intake oversight, assignment, operations, marketing summaries, and security review |

Ownership and assignment checks constrain intake access. Internal consultation notes are excluded from USER response DTOs. Business JWT authentication and the separate ADMIN Basic authentication for Actuator metrics are distinct boundaries.

## Backend Flows

| Flow | Concrete processing path |
|---|---|
| Intake to search | C03 validates and saves intake/material selections/search conditions → C06 creates a `PREVIEW_READY` request → P03 claims execution and returns 202 → query/search/results/explanations → C07/P02 read-back |
| Status and notes | C05/C09 provide the intake ID/version → C10 changes status or C11 records a note in a separate transaction → C05/C09 refresh |
| AI and SSE | Authenticate/validate → Dynamic/Fixed/input-length checks → staged guard/generation accounting → output inspection/masking → response and metrics |

- `intakeId`: intake detail, status, notes, search-request creation, and intake search history.
- `conditionId`: returned in saved search conditions and linked by the server; not required again in the C06 body.
- `searchRequestId`: execution, request detail, and result snapshots.
- `expectedVersion`: send the version read by the client to detect stale writes. It remains optional for compatibility; omission is not equivalent protection.
- Idempotency keys identify supported retry operations. Notes without a key use a bounded duplicate-detection window, not a permanent identity guarantee.
- Partial search completion preserves saved results; explanation retry can target unfinished explanations.

[Detailed backend flows](docs/presentation-2026-10-25/BACKEND_CONCRETE_FLOWS.md) · [Screen–API–Controller mapping](docs/SCREEN_API_CONTROLLER_MAPPING.md) · [ERD](docs/BACKEND_ERD.md) · [DDD and event-storming mapping](docs/BACKEND_DDD_EVENT_STORMING.md)

## Core API Map

| Capability | ID | HTTP endpoint |
|---|---|---|
| Login / current user | C01 / P01 | `POST /api/auth/login` · `GET /api/me` |
| Classification / intake creation | C02 / C03 | `POST /api/intakes/classify-preview` · `POST /api/intakes` |
| Minimal preparation guidance | C04 | `POST /api/legal-intake/minimal` |
| Intake list / detail | C09 / C05 | `GET /api/intakes` · `GET /api/intakes/{id}` |
| Search-request creation | C06 | `POST /api/intakes/{intakeId}/search-requests` |
| Search execution | P03 | `POST /api/intakes/search-requests/{searchRequestId}/execute` |
| Search detail / intake history | C07 / P02 | `GET /api/intakes/search-requests/{searchRequestId}` · `GET /api/intakes/{intakeId}/search-requests` |
| Status / internal note | C10 / C11 | `PATCH /api/intakes/{id}/status` · `POST /api/intakes/{id}/memo` |
| Operations / marketing | C12 / C13 | `GET /api/admin/dashboard/summary` · `GET /api/admin/dashboard/marketing-funnel` |
| Metrics / risk history | C16 / C17 | `GET /actuator/prometheus` · `GET /api/agent/risk/history` |
| AI chat / SSE | S01 / S02 | `POST /api/ai/chat` · `POST /api/ai/chat/stream` |

See the full mapping for per-endpoint authentication, fields, IDs, and controller names. This compact table does not imply identical authorization policies across all routes.

## Operator Experience

| Board | Operational value |
|---|---|
| Marketing | Intake/search counts, current consultation-ready count, and category/region distributions |
| Security and incidents | Review block reasons, protection results, risk history, and incident acknowledgement/resolution |
| Client | Guided intake, preparation guidance, and search requests |
| Lawyer | Review assigned cases and manage status/internal notes |

**Screen 13: observe → inspect risk evidence → decide → act.**

Current C16 metrics, C17 risk history, and Prometheus time series help operators interpret repeated blocked behavior, risky actions, and external-transfer risk signals. Refresh/scrape intervals determine freshness. Missing observations are distinct from measured zero; actual, estimated, accounted, and reserved costs remain separate.

Marketing aggregates describe current database state. Post-consultation conversion and dropout explanations have a separate dummy-demo mode. Stage totals alone do not establish a measured customer conversion or abandonment rate.

## Current Implementation

```text
Minimal legal intake → rule/template-based preparation guidance
Fixed Guard         → configured input-policy checks
Dynamic Guard       → session risk accumulation and restriction
Cost Control        → input limits, staged reservation and accounting
Privacy Output      → supported-pattern masking, including checked SSE output
Search Routing      → explicit execution, persisted results, relevance explanations
Observability       → reason codes, metrics, risk history, operator review
```

## Direction: Commercial Extension

This repository is a documented prototype of the AI-call backbone. Testing showed instability in memvid, so further development will move to a **Spring Boot + FastAPI hybrid with RAG**, with a commercial release planned.

| Layer | Role |
|---|---|
| **Spring Boot** | Single boundary for authentication, role-based access, business transactions, and policy and cost enforcement. Carries over the current implementation. |
| **FastAPI (Python)** | AI processing, retrieval, and memory adapters, connected to Spring only through narrow, explicit JSON contracts. |
| **RAG (planned replacement for memvid)** | Testing showed instability in memvid, so the evidence-oriented retrieval and generation layer will move to RAG. Answers will carry sources and update dates, and reads will stay within the caller's permissions. |

**Principles**

- Security and cost controls are enforced in code before the AI call and never depend on model judgment.
- When evidence is insufficient, the answer is limited and sources and dates are shown.
- Every extension keeps regression checks for normal, failed, and blocked paths.

**Commercial-readiness work (planned)**

- Operations: HTTPS, static frontend hosting, managed secrets, durable storage for business data and budgets
- Accounts and access: a member database and stronger administrator authentication
- Product: attorney-ready consultation summaries, follow-up messaging, and a dashboard based on measured conversion and drop-off

These items are in development and are not completed features; the implemented scope is described under Current Implementation. The service does not claim legal-advice accuracy; it helps prepare consultations with lawyers.

Diagram sources (Mermaid): [`docs/diagrams/*-en.mmd`](docs/diagrams)

## Retrospective and Next Steps

The most valuable learning was to trace a feature beyond its happy path: where it stops, what is persisted, what has already incurred cost, and what the operator can verify afterward.

1. **Deepen Top–Middle–Bottom understanding.** Trace API → Controller → Service/Policy → persistence/external calls → response/metrics, and explain normal, failed, and blocked paths.
2. **Extend security with Python actions.** Start with small NeMo policy-checking/masking actions and verify timeouts, errors, and the contract with existing Spring controls.
3. **Build a small, source-grounded retrieval and generation workflow with RAG.** Begin with official procedures, forms, and FAQs; show sources and document dates; limit answers when evidence is insufficient. Expand later to permission-filtered internal documents and retrieval-injection tests.
4. **Harden the deployment boundary.** HTTPS, production frontend hosting, managed secrets, durable data/budgets, and cross-device regression remain separate from a local demo.

Python actions, the RAG layer, automated follow-up messaging, and measured post-consultation conversion are future work, not completed features.

**The goal is an AI service whose decisions, failures, and costs an operator can understand.**