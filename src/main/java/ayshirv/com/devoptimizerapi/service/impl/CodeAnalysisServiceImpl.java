package ayshirv.com.devoptimizerapi.service.impl;

import ayshirv.com.devoptimizerapi.dto.request.CodeAnalysisRequest;
import ayshirv.com.devoptimizerapi.dto.response.CodeAnalysisResponse;
import ayshirv.com.devoptimizerapi.error.AiParsingException;
import ayshirv.com.devoptimizerapi.prompt.CodePromptBuilder;
import ayshirv.com.devoptimizerapi.service.CodeAnalysisService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class CodeAnalysisServiceImpl implements CodeAnalysisService {

    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public CodeAnalysisServiceImpl(ChatClient.Builder chatClient, ObjectMapper objectMapper) {
        this.chatClient = chatClient.build();
        this.objectMapper = objectMapper;
    }

    @Override
    public CodeAnalysisResponse analyze(CodeAnalysisRequest request) {

        String prompt = CodePromptBuilder.buildPrompt(request);

        String aiResponse = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        try {
            return objectMapper.readValue(aiResponse, CodeAnalysisResponse.class);
        } catch (Exception e) {
            throw new AiParsingException("Failed to parse AI response");
        }
    }
}
