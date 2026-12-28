# Gemini code review lab

개인 저장소에서 GitHub Actions와 Gemini API를 연결해 보는 샘플입니다. SeatOps 코드는 포함하지 않습니다.

## 동작

- PR이 없는 브랜치 push: 변경 diff를 Gemini가 검토하고 Actions 실행 요약에 기록합니다.
- PR 생성·갱신: 변경 diff를 Gemini가 검토하고 PR에 요약 댓글을 남깁니다.
- 열린 PR의 브랜치 push는 PR 경로에서 검토하므로 push 경로의 중복 모델 호출은 건너뜁니다.
- PR 코드 자체는 실행하지 않습니다. PR 이벤트에서는 기본 브랜치의 리뷰 스크립트만 실행합니다.
- 동일 PR 커밋에는 리뷰 댓글을 다시 남기지 않습니다.
- Secret이 없으면 모델 호출 없이 설정 안내만 실행 요약에 남깁니다.

## 설정

1. Google AI Studio에서 Gemini API 키를 발급합니다.
2. 이 저장소의 Settings → Secrets and variables → Actions → New repository secret에 이름 `GEMINI_API_KEY`로 등록합니다. 키를 코드나 채팅에 넣지 마세요.
3. 브랜치에 테스트 코드를 push하고 Actions → Gemini code review → 실행 요약을 확인합니다.
4. 별도 브랜치에서 Java 샘플을 변경해 PR을 열고 댓글을 확인합니다.

모델은 `gemini-3.5-flash-lite`입니다. Gemini 무료 사용 한도와 데이터 처리 조건은 Google AI Studio에서 확인하세요. 모델의 지적은 자동 승인이나 머지 조건이 아닙니다.

## 리뷰 기준

- `review_rules/common.md`: 변경된 diff에서 입증 가능한 동작·보안·데이터·계약·성능·검증 문제를 확인합니다. 스타일 지적이나 변경되지 않은 코드에 대한 추측은 제외합니다.
- `review_rules/seatops.md`: 저장소가 `SeatOps/SeatOps-BE`일 때만 학원 격리, 역할, 예약 동시성, 템플릿 버전, 탈퇴, 헥사고날 경계 및 테스트 기준을 추가합니다. 개인 샘플 저장소에는 적용하지 않습니다.
- SeatOps 기준은 2026-12-28에 확인한 옵시디언 결정의 **리뷰용 발췌**입니다. GitHub Actions는 로컬 옵시디언 볼트를 직접 읽지 않으므로, 팀 결정이 바뀌면 이 파일도 갱신해야 합니다. 볼트 문서가 서로 충돌하거나 diff만으로 판단할 수 없으면 사람 확인이 필요하다고 요약하도록 요청합니다.

Gemini는 최대 5건을 한국어로 반환하고, 각 지적에 파일 경로·심각도·문제·근거·수정 제안을 적습니다. `high`는 보안 침해·데이터 손실·운영 장애 가능성, `medium`은 기능·정합성 위반, `low`는 영향이 제한적인 명확한 문제입니다. 확실한 문제가 없으면 지적을 만들지 않습니다.

## 범위

텍스트 diff를 최대 40개 파일·4만 자까지 보냅니다. 범위를 넘는 파일이나 바이너리는 제외됐다고 표시합니다. 이 샘플은 작은 변경 검증용이며, 큰 PR·fork PR·비공개 코드의 운영 정책은 별도로 정해야 합니다.

## 리뷰 대상 샘플: Hello MVC

Spring Boot 4, Java 21의 간단한 레이어드 구조입니다. Controller → Service → Repository 순서로 호출하며, Repository는 메모리에 데이터를 보관합니다. 앱을 재시작하면 데이터가 지워집니다.

```bash
./gradlew test
./gradlew bootRun
```

| 메서드 | 경로 | 동작 |
|---|---|---|
| GET | `/api/hellos` | 인사 목록 조회 |
| GET | `/api/hellos/{id}` | 인사 하나 조회 |
| POST | `/api/hellos` | `{"message":"Hello, World!"}`로 인사 생성 |
| PATCH | `/api/hellos/{id}` | `{"message":"Hello, Spring!"}`로 문구 수정 |
| DELETE | `/api/hellos/{id}` | 인사 삭제 |

POST는 `201`, DELETE는 `204`, 없는 ID는 `404`, 빈 문구는 `400`을 반환합니다.
