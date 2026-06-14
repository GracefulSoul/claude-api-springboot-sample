# Claude API Spring Boot Sample

Claude API를 Spring Boot 4.0과 Java 25로 통합한 샘플 프로젝트입니다.

## 프로젝트 개요

이 프로젝트는 Anthropic의 Claude API를 Spring Boot 기반 웹 애플리케이션에 통합하는 방법을 보여줍니다.

### 주요 기능

- **대화형 채팅**: 사용자 메시지에 대한 Claude의 응답 받기
- **멀티턴 대화**: 대화 히스토리를 관리하며 지속적인 대화 유지
- **코드 분석**: 코드의 버그, 성능 문제, 보안 취약점 분석
- **코드 생성**: 자연어 설명으로부터 코드 생성
- **문서화 생성**: 자동 JavaDoc 생성
- **테스트 생성**: JUnit 5 기반 단위 테스트 자동 생성
- **코드 리팩토링**: 코드 품질 개선 제안 및 리팩토링

## 기술 스택

- **Java**: 25
- **Spring Boot**: 4.0.0
- **Build Tool**: Maven
- **HTTP Client**: Spring WebClient
- **Reactive**: Project Reactor
- **Logging**: SLF4J with Logback
- **JSON**: Jackson

## 프로젝트 구조

```
src/main/java/com/example/claude/
├── ClaudeApiApplication.java          # 메인 애플리케이션
├── config/
│   ├── ClaudeApiConfig.java           # Claude API 설정
│   └── WebClientConfig.java           # WebClient 빈 설정
├── model/
│   ├── ChatRequest.java               # API 요청 모델
│   └── ChatResponse.java              # API 응답 모델
├── client/
│   └── ClaudeApiClient.java           # Claude API 클라이언트
├── service/
│   ├── MessageService.java            # 메시지 처리 서비스
│   └── CodeAnalysisService.java       # 코드 분석 서비스
└── controller/
    ├── ChatController.java             # 채팅 REST API
    └── CodeAnalysisController.java     # 코드 분석 REST API
```

## 설치 및 실행

### 필수 요구사항

- Java 25 이상
- Maven 3.8.0 이상
- Anthropic Claude API 키

### 1. 저장소 클론

```bash
git clone <repository-url>
cd claude-api-springboot-sample
```

### 2. 환경 변수 설정

```bash
# Windows
set CLAUDE_API_KEY=your-api-key-here

# Linux/Mac
export CLAUDE_API_KEY=your-api-key-here
```

또는 `application.properties`에서 직접 설정:

```properties
claude.api.key=your-api-key-here
```

### 3. 빌드 및 실행

```bash
# 빌드
mvn clean build

# 실행
mvn spring-boot:run

# 또는 JAR 파일로 실행
java -jar target/claude-api-springboot-sample-1.0.0.jar
```

애플리케이션은 `http://localhost:8080`에서 실행됩니다.

## API 엔드포인트

### 채팅 API

#### 1. 단순 메시지 전송

```bash
curl -X POST "http://localhost:8080/api/chat/message?message=Hello"
```

응답:
```json
{
  "message": "Hello",
  "response": "Claude의 응답..."
}
```

#### 2. 대화 시작

```bash
curl -X POST "http://localhost:8080/api/chat/conversation/start?sessionId=session1"
```

#### 3. 대화에 메시지 전송

```bash
curl -X POST "http://localhost:8080/api/chat/conversation/send?sessionId=session1&message=안녕하세요"
```

#### 4. 대화 히스토리 조회

```bash
curl "http://localhost:8080/api/chat/conversation/history?sessionId=session1"
```

#### 5. 대화 삭제

```bash
curl -X DELETE "http://localhost:8080/api/chat/conversation?sessionId=session1"
```

### 코드 분석 API

#### 1. 코드 분석

```bash
curl -X POST "http://localhost:8080/api/code/analyze" \
  -H "Content-Type: application/json" \
  -d '{
    "code": "public class Example { public void test() { } }"
  }'
```

#### 2. 문서화 생성

```bash
curl -X POST "http://localhost:8080/api/code/generate-docs" \
  -H "Content-Type: application/json" \
  -d '{"code": "your code here"}'
```

#### 3. 테스트 생성

```bash
curl -X POST "http://localhost:8080/api/code/generate-tests" \
  -H "Content-Type: application/json" \
  -d '{
    "code": "your code here",
    "language": "java"
  }'
```

#### 4. 코드 리팩토링

```bash
curl -X POST "http://localhost:8080/api/code/refactor" \
  -H "Content-Type: application/json" \
  -d '{"code": "your code here"}'
```

#### 5. 코드 설명

```bash
curl -X POST "http://localhost:8080/api/code/explain" \
  -H "Content-Type: application/json" \
  -d '{"code": "your code here"}'
```

#### 6. 코드 생성

```bash
curl -X POST "http://localhost:8080/api/code/generate" \
  -H "Content-Type: application/json" \
  -d '{
    "description": "fibonacci 수열을 계산하는 함수를 작성해주세요",
    "language": "java"
  }'
```

## 설정 옵션

`application.properties`에서 구성할 수 있는 Claude API 옵션:

```properties
# API 키
claude.api.key=${CLAUDE_API_KEY}

# API 엔드포인트
claude.api.base-url=https://api.anthropic.com

# API 버전
claude.api.version=2024-06-01

# 모델 이름
claude.model=claude-3-5-sonnet-20241022

# 최대 토큰 수 (응답 길이)
claude.max-tokens=1024

# 온도 (0.0-1.0, 높을수록 창의적)
claude.temperature=0.7
```

## Claude API 모델 선택

다양한 Claude 모델을 사용할 수 있습니다:

- `claude-3-5-sonnet-20241022` - 균형잡힌 성능과 속도
- `claude-3-opus-20250219` - 가장 강력한 모델
- `claude-3-haiku-20250307` - 가장 빠른 모델

## 코드 예제

### 기본 메시지 전송

```java
@Autowired
private MessageService messageService;

public void sendMessage() {
  messageService.processMessage("안녕하세요, Claude!")
    .subscribe(response -> System.out.println("응답: " + response));
}
```

### 코드 분석

```java
@Autowired
private CodeAnalysisService codeAnalysisService;

public void analyzeCode() {
  String code = "public void example() { }";
  codeAnalysisService.analyzeCode(code)
    .subscribe(analysis -> System.out.println(analysis));
}
```

### 다중턴 대화

```java
messageService.startConversation("session1").block();
messageService.sendConversationMessage("session1", "안녕").block();
messageService.sendConversationMessage("session1", "너는 누야?").block();
messageService.getConversationHistory("session1").block();
```

## 에러 처리

API는 다음과 같은 에러 응답을 반환할 수 있습니다:

```json
{
  "error": "Failed to process message"
}
```

HTTP 상태 코드: `500 Internal Server Error`

## 성능 최적화

- **비동기 처리**: Project Reactor를 활용한 논블로킹 처리
- **캐싱**: 대화 히스토리 메모리 내 관리
- **연결 재사용**: WebClient의 연결 풀링

## 보안 주의사항

1. **API 키 보안**:
   - 환경 변수로 관리
   - 코드에 하드코딩하지 말 것
   - Git에 커밋하지 말 것

2. **입력 검증**:
   - 사용자 입력은 항상 검증
   - SQL 인젝션, XSS 주의

3. **요청 제한**:
   - API 호출 회수 제한 구현 권장
   - Rate limiting 추가 가능

## 라이센스

MIT License

## 참고 자료

- [Anthropic Claude API 문서](https://platform.claude.com/docs)
- [Spring Boot 공식 문서](https://spring.io/projects/spring-boot)
- [Project Reactor 문서](https://projectreactor.io/)
- [Spring WebClient 가이드](https://spring.io/guides/gs/reactive-rest-service/)
