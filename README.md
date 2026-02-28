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
## CURL
```
curl --location 'http://localhost:8080/api/v1/code/analyze' \
--header 'Content-Type: application/json' \
--header 'Accept: application/json' \
--data '{
  "code": "public class Test { public static void main(String[] args) { for(int i=0;i<10;i++){ System.out.println(i); } } }",
  "language": "Java",
  "level": "beginner"
}'
```

## Response
```
{
    "explanation": "This is a minimal Java program with a single class Test and a main method. The main method runs a for loop from i = 0 to i < 10 and prints each value of i to standard output. There are no inputs, no error handling, and no external resources used.",
    "timeComplexity": "O(n) time where n is the loop bound (10 in this code). For the current literal bound (10) the cost is O(1) constant, but if the bound is considered variable the complexity is linear, O(n).",
    "spaceComplexity": "O(1) constant extra space. The program uses a fixed number of primitive variables and no additional data structures.",
    "improvements": [
        "Replace the magic number 10 with a named constant (e.g. private static final int LIMIT = 10) or make it configurable via command-line arguments.",
        "If used in a larger application, consider using a logging framework (e.g. java.util.logging or SLF4J) instead of System.out.println for better control over output and log levels.",
        "If you want more concise/functional style, use IntStream.range(0, limit).forEach(System.out::println) (Java 8+), which makes the intent explicit.",
        "Add a package declaration and class-level Javadoc to make the code suitable for inclusion in a codebase.",
        "If you parameterize the bound, validate command-line arguments and handle NumberFormatException when parsing integers.",
        "Add unit tests. To test printing, redirect or mock System.out so you can assert the output."
    ],
    "cleanCodeSuggestions": [
        "Format code with consistent indentation and spacing: place braces and line breaks according to project style conventions.",
        "Give the class a more descriptive name than Test if it represents a specific behavior or example.",
        "Avoid embedding implementation details directly in main; extract logic into well-named methods for readability and testability (e.g., printRange(int limit)).",
        "Avoid magic numbers: use named constants or variables instead of literal 10.",
        "Add minimal comments or Javadoc describing the purpose of the program if it isn’t self-evident.",
        "Keep main small: delegate logic to other methods so main is an entry point only."
    ]
}
```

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
