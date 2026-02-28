package ayshirv.com.devoptimizerapi.prompt;

import ayshirv.com.devoptimizerapi.dto.request.CodeAnalysisRequest;

public class CodePromptBuilder {

    public static String buildPrompt(CodeAnalysisRequest request) {

        return """
        You are a senior software engineer.

        Analyze the following %s code.

        Return STRICT JSON format:
        {
          "explanation": "...",
          "timeComplexity": "...",
          "spaceComplexity": "...",
          "improvements": [],
          "cleanCodeSuggestions": []
        }

        Code:
        %s
        """.formatted(request.getLanguage(), request.getCode());
    }
}