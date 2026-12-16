<p align="center">
  <a href="assets/design-mockups/contract-handshake.jpg"><img src="assets/design-mockups/contract-handshake.jpg" alt="Legal Intake System · 기존 계약·악수 디자인 시안" width="960"></a>
</p>

# Security-Aware Legal AI Intake System

[English](README.md) | **한국어**

## 기존 디자인 시안

아래 네 이미지는 기존 서비스·화면 디자인 시안입니다. 실제 구현 화면의 스크린샷과 구분합니다.

<table>
  <tr>
    <td align="center"><a href="assets/design-mockups/consultation-overview.png"><img src="assets/design-mockups/consultation-overview.png" alt="상담 서비스 시안" height="220"></a><br>상담 서비스 시안</td>
    <td align="center"><a href="assets/design-mockups/mobile-login-concept.png"><img src="assets/design-mockups/mobile-login-concept.png" alt="모바일 로그인 시안" height="220"></a><br>모바일 로그인 시안</td>
  </tr>
  <tr>
    <td align="center"><a href="assets/design-mockups/consultation-readiness.png"><img src="assets/design-mockups/consultation-readiness.png" alt="상담 준비 시안" height="220"></a><br>상담 준비 시안</td>
    <td align="center"><a href="assets/design-mockups/contract-handshake.jpg"><img src="assets/design-mockups/contract-handshake.jpg" alt="계약·악수 콘셉트" height="220"></a><br>계약·악수 콘셉트</td>
  </tr>
</table>

<!-- PROJECT_EVOLUTION:START -->
## 적용 개발 원칙과 프로젝트 발전 순서

**기존 10가지 AI Technical PM 운영 원칙으로 개발한 1·2·3 프로젝트를 기반으로, 진화한 designed + grilled + feedbacked Loop + Graph 방법론을 적용해 Legal AI 2차 상업화 개발을 진행할 계획입니다.** 아래 표에는 기존 개발 결과물과 후속 보안 리팩터링 실습, 새로운 방법론과 2차 개발안을 함께 정리했습니다.

| 순서 | 원칙·저장소 | 핵심 개발 내용과 발전 방향 |
|---|---|---|
| **0. 적용 개발 원칙** | [**AI Technical PM Operating Principles**](https://github.com/ai-agent-orchestrator/ai-technical-pm-checklist#ai-technical-pm-operating-principles) | 기술 PM·시장 중심 포지셔닝, AI 시대 개발 방식, 초반 유연·후반 확정, 개발·운영·검증의 균형을 적용합니다. 전체·중간·세부 구조를 이해하고, 이벤트를 코드에 연결하며, 모듈별 완료 검증·오류 시 중단·최종 산출물 구축까지 이어지는 **10가지 운영 원칙**입니다. |
| **1차 개발 묶음 · 1~3** | **기존 10가지 운영 원칙 적용** | 아래 세 공개 프로젝트는 0번 운영 원칙을 적용해 개발한 결과물입니다. 서비스 기반 구축 → Python 기능 확장·검증 → 재사용 RAG·리서치 모듈로 이어집니다. |
| **1. 법률 AI 서비스 기반** | [**legal-ai-intake-system**](https://github.com/ai-agent-orchestrator/legal-ai-intake-system/blob/main/README.ko.md) | **Spring Boot 기반 법률 접수·상담 준비 프로토타입.** 선택형 접수·사건 분류·준비 자료·공개 정보 검색, 변호사 배정·상태·내부 메모를 연결했습니다. 인증·역할/문의 접근 권한, 입력·세션·출력 보안, 개인정보 마스킹·비용 통제, 운영·마케팅 집계와 위험 이력·Incident·지표 관측을 함께 정리했습니다. [최종 보고서 PDF](https://github.com/ai-agent-orchestrator/legal-ai-intake-system/blob/main/docs/presentation-pdfs/LEGAL_AI_INTAKE_TEAM_PROJECT_REPORT_FINAL_2026-10-26.pdf). |
| **2. Python 기능 확장·검증** | [**legal-intake-fastapi-lab**](https://github.com/ai-agent-orchestrator/legal-intake-fastapi-lab/blob/main/README.ko.md) | **FastAPI 단독에서 접수·비동기 안내·법률 마케팅을 검증.** 보안 action 9개(문맥·세션 위험·입력 정책·마스킹·실행 용량·예산·출력 정책·마케팅 검토·위험 기록), 용량 확보→예산 예약→호출→정산→반환을 연결했습니다. 게시글·후기·M01 요약·M02 답변 초안까지 **11개 API**로 제한하며, 검사한 초안만 제공하고 자동 외부 게시하지 않습니다. 검색·RAG는 3번 저장소로 분리합니다. |
| **3. 재사용 RAG·리서치 설계** | [**langchain-rag-research-agent**](https://github.com/ai-agent-orchestrator/langchain-rag-research-agent/blob/main/README.ko.md) | **구 `python-memvid-guardrail`에서 확장한 검색·브리프·리서치 모듈.** memvid는 테스트 환경에서 쓰기가 불안정해 **Chroma 기반 RAG를 개발 기본값**으로 확정했습니다. 키워드+벡터 하이브리드 검색·리랭킹, 보호 구간·토큰 예산·근거 없으면 생성 중단을 설계했습니다. **LangGraph State·엣지**가 분기·재시도·중단·비용을 통제하고, 리서치는 계획→찬성·반대·한계 검색→추출·비교→누락 재검색→작성·검증으로 분업합니다. 도메인 필터와 보안 어댑터를 분리하고, **골든룰 엣지·유사도·놀람도 세 신호**는 공개 구조만 제공합니다. 보정 가중치·게이트와 후속 엔진 개발은 비공개이며, 합성·규칙 기반 시험과 실제 모델 품질 검증은 구분합니다. |
| **4. Legal AI 보안 리팩터링** | [**legal-security-refactor**](https://github.com/ai-agent-orchestrator/legal-security-refactor#readme) | **Legal AI 접수 서비스의 보안 리팩터링 실습.** OpenShell 샌드박스 하나에서 React·Spring·FastAPI를 연결하고, 6계층 가드레일·사건별 데이터 격리·온톨로지 기반 RAG 인용 검증을 모의 모델로 확인합니다. [최종 설계·개발계획서](https://github.com/ai-agent-orchestrator/legal-security-refactor/blob/main/docs/FINAL_DEVELOPMENT_PLAN.md). |
| **방법론 진화 · 2차 개발에 적용** | [**designed + grilled + feedbacked Loop + Graph**](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md) | 1~3의 개발 경험을 바탕으로 설계→질문·검증→계획→피드백→전체 구조 재검토→구현을 반복합니다. `/draft → /grillme → /plan → /feedback → /zoomout → /nightcoding` 루프와 모듈·의존 관계·검증 경로를 연결한 Graph로 모듈 검증과 전체 통합·리팩토링을 함께 수행할 계획입니다. [방법론 소개·시각 자료](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md) · [Loop + Graph 가이드](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/docs/loop-graph-dark.pdf). |
| **2차 개발안 · Legal AI 상업화** | **Spring + FastAPI 통합 → [legal-ai-intake-final](https://github.com/ai-agent-orchestrator/legal-ai-intake-final) (비공개 · 상업화)** | **Spring + FastAPI 통합·비공개 상용화 단계는 Legal AI 2차 개발안에 해당하며, 실제 개발 저장소는 [legal-ai-intake-final](https://github.com/ai-agent-orchestrator/legal-ai-intake-final) (비공개 · 상업화)입니다.** 위의 진화한 **Loop + Graph 방법론을 적용해 개발할 계획**이며, 1~3에서 검증한 보안·검색 모듈을 재사용해 Spring 인증·인가·업무 경계와 FastAPI AI 처리를 연결합니다(`spring-fastapi-async-refactor` 후속 방향). 도메인 온톨로지·자체 DB·다층 보안을 갖춘 Legal AI로 발전시키는 후속 개발·출시 계획입니다. [Legal AI의 위치와 공통 개발 기반](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md). |

### 방법론의 진화와 Legal AI 2차 개발안

[![경험을 기반으로 Loop + Graph를 갱신하며 다음 개발·상업화에 적용하는 발전 흐름](assets/methodology/loop-graph-evolution.png)](assets/methodology/loop-graph-evolution.png)

[![designed + grilled + feedbacked Loop + Graph를 공통 기반으로 하는 Multi-Agent Core·Legal AI·Medical AI](assets/methodology/three-domains-loop-graph.png)](assets/methodology/three-domains-loop-graph.png)

**이 문서의 2차 개발안은 두 번째 그림의 Legal AI 영역입니다.** 기존 1~3의 결과물을 재사용하고, 진화한 방법론을 적용해 Spring + FastAPI 통합과 별도 비공개 Legal AI 상업화 개발로 이어갈 계획입니다. [방법론 원문](https://github.com/ai-agent-orchestrator/ai-agent-orchestrator/blob/main/README.md)

<!-- PROJECT_EVOLUTION:END -->

> 고객은 선택하고, 챗봇은 정리하며, 운영자는 근거를 보고 통제합니다.

**최종 자료:** [팀 프로젝트 결과보고서 PDF · 76쪽](docs/presentation-pdfs/LEGAL_AI_INTAKE_TEAM_PROJECT_REPORT_FINAL_2026-10-26.pdf) · [보고서 목차·편집 원본](docs/presentation-2026-10-25/FINAL_REPORT_STRUCTURE.md)

## 목차

1. [★ PM Positioning](#pm-positioning)
2. [★ PM Multi-Layer Analysis](#pm-multi-layer-analysis)
3. [★ Problem → Solution](#problem--solution)
4. [★ Security Architecture](#security-architecture)
5. [★ 차단 이유를 읽을 수 있어야 합니다](#차단-이유를-읽을-수-있어야-합니다)
6. [★ Product Introduction](#product-introduction)
7. [★ 핵심 기능 Flow](#핵심-기능-flow)
8. [★ 백엔드 구체적 흐름](#백엔드-구체적-흐름)
9. [★ 핵심 API](#핵심-api)
10. [★ 쉬운 운영 관리 · Boards](#쉬운-운영-관리--boards)
11. [★ 직관적인 실시간 보안 관측·대응 시스템](#직관적인-실시간-보안-관측대응-시스템)
12. [★ Current Implementation](#current-implementation)
13. [★ Core Message](#core-message)
14. [★ 이번 설계의 의미](#이번-설계의-의미)
15. [★ 확장 개발 · 상용화 방향](#확장-개발--상용화-방향)

<a id="pm-positioning"></a>

## 1. ★ PM Positioning

법률 문의를 상담 준비로 연결하고, AI의 보안·비용까지 운영할 수 있도록 설계한 PM 중심 프로젝트입니다.

**시장 문제 → 선택형 UX → 보안·비용 통제 → 운영 관측**을 하나의 흐름으로 연결했습니다.

[PM·보안·운영 핵심 PDF](docs/presentation-pdfs/PM_SECURITY_CORE_DARK_TABLET.pdf)

<a id="pm-multi-layer-analysis"></a>

## 2. ★ PM Multi-Layer Analysis

하나의 서비스를 **시장·의뢰인·변호사·기술·보안·운영**의 여섯 관점으로 나누어 설계했습니다.

| 관점 | 설계에 반영한 내용 |
|---|---|
| **시장** | 초기 문의를 구조화해 상담 준비로 연결하고, 전환 손실 감소 가설을 검증할 기반을 만듭니다. |
| **의뢰인** | 법률 유형을 몰라도 선택할 수 있도록 짧은 설명·선택형 질문·준비 자료 안내를 제공합니다. |
| **변호사** | 사건 유형·당사자·자료를 상담 전에 확인해 기본 사실 확인과 쟁점 검토를 돕습니다. |
| **기술** | 입력·응답 계약을 정형화하고 DTO 검증·사유 코드·지표를 연결합니다. |
| **보안** | 위험 요청·반복 공격·과도한 비용을 통제하고 출력의 개인정보 재노출을 줄입니다. |
| **운영** | 문의·검색·상담 준비 현황과 차단 사유·비용·위험 이력을 근거로 판단합니다. |

전환 손실 감소는 제품 가설입니다. 현재 집계만으로 실제 전환율 개선을 입증했다고 설명하지 않습니다.

<a id="problem--solution"></a>

## 3. ★ Problem → Solution

![시장·UX·기술·보안·운영·확장 관점의 Problem → Solution](docs/presentation-pdfs/assets/PM_PROBLEM_SOLUTION.png)

<a id="security-architecture"></a>

## 4. ★ Security Architecture

| 통제 | 핵심 역할 |
|---|---|
| **Fixed Guard** | 탈옥·프롬프트 주입·법률 위해·비밀 요청·인증 우회 차단 |
| **Dynamic Guard** | 같은 세션의 반복 위험을 누적하고 세션 제한 |
| **Cost Control** | 입력·출력 범위와 예산을 확인하고 단계별 예약·정산 |
| **Privacy Output Guard** | 응답·SSE 출력의 개인정보 패턴 마스킹 |
| **Observability** | 사유 코드·비용·위험 이력·지표를 관리자 화면에서 확인 |

화면13은 **요청 위험 패턴 80점 차단 권고**와 **대화 누적 100점 등 세션 제한**을 구분해 보여줍니다.

<a id="차단-이유를-읽을-수-있어야-합니다"></a>

## 5. ★ 차단 이유를 읽을 수 있어야 합니다

운영자는 **HTTP 상태 + 정책 사유 + 세부 사유 + 보호 결과**를 함께 확인합니다.

| 구분 | 대표 표시 | 읽는 기준 |
|---|---|---|
| 고정 정책 | `BLOCKED_JAILBREAK`, `BLOCKED_PROMPT_INJECTION`, `BLOCKED_LEGAL_HARM`, `BLOCKED_SECRET_REQUEST`, `BLOCKED_AUTH_BYPASS` | 어떤 위험 정책에 의해 입력이 차단됐는지 구분합니다. |
| 비용·입력 길이 | `COST_LIMIT_BLOCKED` / `REQUEST_TOO_LONG` | 공통 비용 사유와 세부 길이 사유를 구분합니다. 분기별 `reasonCode`·`detailCode`를 함께 읽습니다. |
| 세션 반복 제한 | `DYNAMIC_SESSION_BLOCKED` | 이전 위험 요청이 누적된 세션의 제한 상태입니다. 현재 문장만의 위험 판정과 다릅니다. |
| 개인정보 출력 보호 | 지원 패턴·필드의 마스킹, `PII_OUTPUT_MASKED` 보호 결과 표시 | 모든 요청의 `reasonCode`로 반환된다는 뜻이 아닙니다. 마스킹 결과·지표를 경로별로 확인합니다. |

AI 응답은 HTTP200이어도 `blocked`·`fallback`과 사유 필드를 함께 확인합니다. 개인정보 마스킹은 지원 패턴·필드 범위에 적용합니다.

<a id="product-introduction"></a>

## 6. ★ Product Introduction

**고객은 선택하고, 챗봇은 정리한다.**

문의 목적·사건 유형·당사자 위치·핵심 사실·보유 자료·다음 단계를 입력하면, 규칙·템플릿으로 문의 유형과 준비 자료를 안내합니다. 초기 안내는 LLM을 호출하지 않으며, 저장된 검색 조건을 활용하는 검색문 구성·관련성 설명을 별도 LLM 단계로 연결했습니다.

**[★ 제품 설명 PDF 다운로드](docs/presentation-pdfs/PRODUCT_INTRODUCTION_DARK_TABLET.pdf?raw=true)**

| 사용자 | 사용하는 기능 |
|---|---|
| USER | 선택형 접수 → 간단 안내 → 공개 정보 검색 |
| LAWYER | 배정 문의 → 자료 확인 → 상태·내부 메모 |
| ADMIN | 전체 현황·배정 → 보안·비용 → 화면13 위험 요약 |

<a id="핵심-기능-flow"></a>

## 7. ★ 핵심 기능 Flow

[![핵심 기능 Flow: 고객 입력에서 변호사 검토, 운영 현황까지](docs/diagrams/intake-core-flow-ko.png)](docs/diagrams/intake-core-flow-ko.svg)

변협 전용 API가 아닌 네이버 공개 웹 검색입니다. 내부 상담 메모는 USER 응답에서 제외하며, 개인정보 마스킹은 지원 패턴에 적용합니다.

<!-- BACKEND_CONCRETE_FLOWS:START -->
<a id="백엔드-구체적-흐름"></a>

## 8. ★ 백엔드 구체적 흐름

HTTP 진입점 → 서비스·정책 → 저장·응답·관측을 세 흐름으로 연결했습니다. 현재 소스 기준이며 새 실행 검수 결과는 아닙니다.

### 1. 문의 등록 → 검색 요청 → 실행·결과 → 이력

[![문의 등록, 검색 요청, 실행·결과, 이력 흐름](docs/diagrams/backend-intake-to-search-ko.png)](docs/diagrams/backend-intake-to-search-ko.svg)

- **자동 연쇄 실행이 아닙니다.** C03 저장, C06 요청 생성, P03 실행은 각각 별도 요청입니다. C08 수동 저장과 P03 내부 저장도 별도 경로입니다.
- `conditionId`는 서버가 연결하므로 C06 본문으로 다시 보내지 않습니다. 검색 실행·상세·결과 추가에는 `searchRequestId`, 문의별 이력에는 `intakeId`를 사용합니다.
- 조회·검색 접근은 문의 소유자·배정 변호사·ADMIN 범위입니다. P03의 PARTIAL 상태에서 `retryExplanation:true`를 보내면 저장 결과를 유지하며 미완료 설명만 재시도합니다.

### 2. 상태 변경·상담 메모 → 문의 재조회

[![상태 변경·상담 메모와 문의 재조회 흐름](docs/diagrams/backend-status-and-memo-ko.png)](docs/diagrams/backend-status-and-memo-ko.svg)

- 상태와 메모는 **각각 별도 트랜잭션**이며 서로를 자동 호출하지 않습니다. 동일 문의 행 잠금으로 상태 변경·메모·재배정을 직렬화합니다.
- `expectedVersion`은 현행 호환 정책상 선택값입니다. 보내야 오래된 편집을409로 검출합니다. 같은 상태와 기존 메모 재전송 판별은 버전 검사보다 먼저 수행합니다.
- 메모 키가 없으면 같은 작성자·같은 내용의 기본120초 재전송 추정만 적용하며 영구 멱등 보장이 아닙니다. C11의201은 새 저장과 기존 응답 재전송 모두에 사용하므로 헤더·ID로 구분합니다.

### 3. AI 동기·SSE → 사유·비용·마스킹·지표

[![AI 동기·SSE 요청의 사유·비용·마스킹·지표 흐름](docs/diagrams/backend-ai-sse-guard-cost-ko.png)](docs/diagrams/backend-ai-sse-guard-cost-ko.svg)

- S02는 공급자 원본 조각을 내부 버퍼에 모은 뒤 **전체 출력 검사·패턴 마스킹 후** 전송합니다. 원본 토큰을 실시간으로 그대로 중계하지 않습니다.
- 출력이 차단돼도 이미 생성한 답변 비용은 남습니다. 입력 Guard·답변·출력 Guard는 각각 비용 처리 단계입니다. C16 조회는 LLM을 호출하지 않습니다.
- `reason`은 기존 호환 필드이며 공통 사유·세부 사유가 항상 같은 의미는 아닙니다. `usageAvailable`·`costSource`가 없는 분기에서 임의의0·실측으로 해석하지 않습니다.
- 초기 화면02~04의 규칙·템플릿 안내와 이 S01·S02 AI 파이프라인은 구분합니다. Prometheus는 지표이고, DB 위험 이력·Incident는 별도 저장·조회 경로입니다.

[편집 원본·코드 대조 진입점](docs/presentation-2026-10-25/BACKEND_CONCRETE_FLOWS.md) · [제품 소개 PDF 11~13쪽](docs/presentation-pdfs/PRODUCT_INTRODUCTION_DARK_TABLET.pdf)
<!-- BACKEND_CONCRETE_FLOWS:END -->

<a id="핵심-api"></a>

## 9. ★ 핵심 API

| 기능 | 번호 | HTTP API |
|---|---|---|
| 로그인·현재 사용자 | C01 · P01 | `POST /api/auth/login` · `GET /api/me` |
| 분류·문의 접수 | C02 · C03 | `POST /api/intakes/classify-preview` · `POST /api/intakes` |
| 간단 안내 | C04 | `POST /api/legal-intake/minimal` |
| 문의 목록·상세 | C09 · C05 | `GET /api/intakes` · `GET /api/intakes/{id}` |
| 검색 요청·실행 | C06 · P03 | `POST /api/intakes/{intakeId}/search-requests` · `POST /api/intakes/search-requests/{searchRequestId}/execute` |
| 검색 결과·이력 조회 | C07 · P02 | `GET /api/intakes/search-requests/{searchRequestId}` · `GET /api/intakes/{intakeId}/search-requests` |
| 상태·메모 | C10 · C11 | `PATCH /api/intakes/{id}/status` · `POST /api/intakes/{id}/memo` |
| 운영·마케팅 | C12 · C13 | `GET /api/admin/dashboard/summary` · `GET /api/admin/dashboard/marketing-funnel` |
| 지표·위험 이력 | C16 · C17 | `GET /actuator/prometheus` · `GET /api/agent/risk/history` |
| AI 질문·SSE | S01 · S02 | `POST /api/ai/chat` · `POST /api/ai/chat/stream` |

[전체 화면·API·Controller 매핑 및 인증·Postman 입력값](docs/SCREEN_API_CONTROLLER_MAPPING.md)

업무 API의 JWT·역할/문의 접근 권한과 C16의 별도 ADMIN Basic 인증을 구분합니다. 운영 집계는 실데이터, 상담 후 전환·이탈 사유는 별도 더미 시연입니다.

<a id="쉬운-운영-관리--boards"></a>

## 10. ★ 쉬운 운영 관리 · Boards

마케팅·보안 현황 처리·고객·변호사 업무를 역할별 보드로 쉽게 관리합니다.

| 보드 | 운영 목적·기능 |
|---|---|
| **마케팅 보드** | 문의·검색·현재 상담 준비·유형/지역 분포 확인. 상담 후 전환·이탈 분석은 별도 더미 시연 |
| **보안 현황·처리 보드** | 차단·비용·보호 결과·위험 이력 확인, Incident 확인·종결 |
| **고객 보드** | 선택형 문의 접수·준비 자료 안내·검색 요청 |
| **변호사 보드** | 배정 문의·사건 자료 검토, 상태·내부 상담 메모 관리 |

<a id="직관적인-실시간-보안-관측대응-시스템"></a>

## 11. ★ 직관적인 실시간 보안 관측·대응 시스템

**관측 → 위험 근거 확인 → 운영자 판단 → Incident 확인·종결**로 이어집니다.

C16 현재 지표·C17 위험 이력·Prometheus 시계열을 연결해 반복 차단·위험 행동·외부 전송 위험 신호를 쉽게 확인합니다. 실시간은 수집·갱신 주기 기준이며, 관측 화면이 모든 위험에 자동 대응하는 것은 아닙니다.

결측과 실제0, 실사용·추정·정산·진행 예약 비용을 구분합니다. `REQUEST_TOO_LONG`은 비용 세부 사유, `PII_OUTPUT_MASKED`는 보호 결과입니다. 요청80점 차단 권고와 대화 누적100점 등 세션 제한도 별도 기준입니다.

문의 단계별 집계만으로 실제 전환율·이탈률을 계산하지 않습니다. 실제 측정에는 고객 여정·상담 결과·수집 기준이 필요합니다.

<a id="current-implementation"></a>

## 12. ★ Current Implementation

```text
Minimal Legal Intake Flow
-> POST /api/legal-intake/minimal

Fixed Guard
-> Jailbreak / Prompt Injection / Legal Harm / Secret Request / Auth Bypass

Dynamic Guard
-> sessionId 기반 riskScore 누적과 반복 위험 세션 차단

Cost Control
-> 긴 입력과 예상 토큰 비용 제한

Privacy Output Guard
-> 개인정보 입력 허용, 출력 마스킹

Metric
-> guardrail block, cost block, dynamic block, privacy output masking, llm call prevented
```

보안·비용 흐름은 다크 태블릿용 PDF로 확인할 수 있습니다.

| 자료 | 주요 내용 |
|---|---|
| [Cost Control PDF](docs/presentation-pdfs/COST_CONTROL_DARK_TABLET.pdf) | A4~A7 예산 차단·생성 후 차단 개선, V02~V03·C1 실제 usage·예약 종료·OpenAI 증가 대조 |
| [Error Stop Flow PDF](docs/presentation-pdfs/ERROR_STOP_FLOW_DARK_TABLET.pdf) | A1 입력 101자·A2 비밀 요청 사전 차단, B2 시간 초과 후 추정 정산 |
| [Dynamic Guard PDF](docs/presentation-pdfs/DYNAMIC_GUARD_DARK_TABLET.pdf) | A3-1 같은 세션 위험 반복 차단, A3-2 정상 질문으로 바꿔도 차단 유지 |

각 PDF는 **실험 번호·제목 → 확인 의미 → 관측 결과 → 원본 캡처 → 비용·OpenAI 사용량 대조** 순서로 읽습니다. [전체 실험·결과 매칭표](docs/presentation-pdfs/EXPERIMENT_RESULT_MAPPING.md)에서 증거를 찾을 수 있습니다. 모의 장부와 실제 공급자 사용량을 구분하며, 기록이 없는 B1·C1-300은 미검증으로 남겼습니다.

<a id="core-message"></a>

## 13. ★ Core Message

```text
고객은 선택하고, 챗봇은 정리하며,
보안은 LLM 호출 전에 통제하고,
운영자는 metric으로 관찰한다.
```

<a id="이번-설계의-의미"></a>

## 14. ★ 이번 설계의 의미

최근 기업용 AI에서는 모델 활용과 함께 정책에 따른 사용 통제, 개인정보 보호, 비용 관리와 운영 관측을 중요하게 다루고 있습니다. [OpenAI의 보안·운영 구성](https://learn.chatgpt.com/docs/enterprise/security-cookbook)과 [Claude의 관리자 분석·비용 관리 기능](https://claude.com/resources/articles/giving-admins-more-visibility-and-control-over-claude-usage-and-spend)에서도 이러한 방향을 확인할 수 있습니다.

이번 프로젝트에서는 Fixed Guard, Dynamic Guard, Privacy Output Guard, Cost Control을 모듈로 나누고, reasonCode·Metric·운영 조회 API로 처리 결과를 확인할 수 있도록 설계·구현했습니다. 법률 문의 서비스에 이 구조를 적용하면서, 기업용 AI에서 중요하게 다루는 통제와 관측의 기초 구조를 직접 설계하고 구현해본 데 의미가 있습니다.

<a id="확장-개발--상용화-방향"></a>

## 15. ★ 확장 개발 · 상용화 방향

현재 저장소는 법률 문의 접수와 AI 호출 통제(보안·비용·관측)를 검증한 프로토타입입니다. memvid는 테스트 후 불안정성이 확인되어 **Spring Boot + FastAPI 하이브리드 + RAG** 구조로 전환해 확장 개발을 진행할 계획이며, 상용 서비스 출시를 목표로 합니다.

| 계층 | 역할 |
|---|---|
| **Spring Boot** | 인증·역할 권한, 업무 트랜잭션, 정책·비용 통제를 담당하는 단일 경계입니다. 현재 구현을 그대로 계승합니다. |
| **FastAPI (Python)** | AI 처리·검색·메모리 어댑터를 담당합니다. Spring과는 좁고 명시적인 JSON 계약으로만 연결합니다. |
| **RAG (memvid에서 전환 예정)** | memvid를 테스트한 결과 불안정성이 확인되어, 근거 중심 검색·생성 계층을 RAG로 전환할 계획입니다. 답변에 출처·갱신일을 함께 제공하고, 호출자의 권한 범위 안에서만 조회하는 설계 원칙은 유지합니다. |

**설계 원칙**

- 보안·비용 통제는 AI 호출 앞단에서 코드로 강제하며, 모델의 판단에 의존하지 않습니다.
- 근거가 부족하면 답변 범위를 제한하고, 출처와 갱신일을 표시합니다.
- 모든 확장에서 정상·실패·차단 경로의 회귀 검증을 유지합니다.

**상용화 준비 항목 (개발 계획)**

- 운영 환경: HTTPS, 정적 프론트 배포, 비밀값 관리, 업무 DB·예산 장부의 영속 저장
- 계정·권한: 회원 DB, 관리자 인증 강화
- 서비스 기능: 변호사 전달용 상담 요약, 고객 후속 안내 연동, 실측 기반 전환·이탈 분석 대시보드

위 항목은 개발 중인 계획이며 구현 완료 기능과 구분합니다. 현재 구현 범위는 [Current Implementation](#current-implementation)을 따릅니다. 이 서비스는 법률 자문의 정확성을 보증하지 않으며, 변호사 상담을 준비하는 도구입니다.

다이어그램 원본(Mermaid): [`docs/diagrams/*-ko.mmd`](docs/diagrams)
