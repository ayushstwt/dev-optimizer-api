package ayshirv.com.devoptimizerapi.controller;

import ayshirv.com.devoptimizerapi.dto.request.CodeAnalysisRequest;
import ayshirv.com.devoptimizerapi.dto.response.CodeAnalysisResponse;
import ayshirv.com.devoptimizerapi.service.CodeAnalysisService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/code")
@RequiredArgsConstructor
public class CodeAnalysisController {

    private final CodeAnalysisService service;

    @PostMapping("/analyze")
    public ResponseEntity<CodeAnalysisResponse> analyze(
            @Valid @RequestBody CodeAnalysisRequest request) {

        return ResponseEntity.ok(service.analyze(request));
    }
}
