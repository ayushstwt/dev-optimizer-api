# DevOptimizer

DevOptimizer is an AI-powered backend API built with Spring Boot and Spring AI that analyzes source code, explains logic, evaluates time & space complexity, and provides optimization and clean code suggestions in structured JSON format.

---

##  What It Does

Send source code → Get intelligent analysis.

### Example Response

```json
{
  "explanation": "This Java program prints numbers from 0 to 9 using a for loop.",
  "timeComplexity": "O(n)",
  "spaceComplexity": "O(1)",
  "improvements": [
    "Use proper indentation",
    "Extract loop logic into a separate method"
  ],
  "cleanCodeSuggestions": [
    "Follow naming conventions",
    "Add comments for clarity"
  ]
}
```

---

## Tech Stack

- Java 21
- Spring Boot
- Spring AI
- OpenAI / Azure OpenAI
- Jackson (JSON Parsing)
- Lombok
- Maven

---

Layered architecture with clean separation of concerns.

---

## API Endpoint

### Analyze Code

```
POST /api/v1/code/analyze
```

### Request Body

```json
{
  "code": "public class Test { public static void main(String[] args) { for(int i=0;i<10;i++){ System.out.println(i); } } }",
  "language": "Java",
  "level": "beginner"
}
```

---

##  Configuration

Add your OpenAI key in `application.yml`:

```yaml
spring:
  ai:
    openai:
      api-key: ${OPENAI_API_KEY}
      chat:
        options:
          model: gpt-4o-mini
          temperature: 0.3
```

---

##  Environment Variable

```bash
export OPENAI_API_KEY=your_api_key_here
```

Windows:

```bash
setx OPENAI_API_KEY "your_api_key_here"
```

---

## Features

- Structured JSON AI output
- Prompt templating
- Custom DTO mapping
- AI response parsing
- Global exception handling
- Clean layered architecture
- Environment-based configuration

---

##  Error Handling

Custom exception:

- `AiParsingException`
- Validation errors
- Global exception handler

Example Error Response:

```json
{
  "errorCode": "AI_RESPONSE_PARSE_ERROR",
  "message": "Failed to parse AI response"
}
```

---

##  Future Enhancements

- JWT Authentication
- Rate limiting (Bucket4j)
- Usage tracking
- Cost monitoring
- SQL generator endpoint
- Unit test generator
- Code refactor endpoint
- RAG integration

---

##  Use Cases

- Developer productivity tools
- Backend learning platform
- AI-powered IDE assistant
- Interview preparation support
- Code review automation

---

##  Run Locally

```bash
mvn clean install
mvn spring-boot:run
```

Server runs at:

```
http://localhost:8080
```

---

##  Why This Project?

DevOptimizer demonstrates:

- AI integration in backend systems
- Production-ready API design
- Clean architecture principles
- Structured AI response handling
- Real-world SaaS foundation

---

##  Author

Ayush Shrivastava  
Backend Developer | Spring Boot | AI Integration Enthusiast

---
