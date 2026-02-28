package ayshirv.com.devoptimizerapi.service;

import ayshirv.com.devoptimizerapi.dto.request.CodeAnalysisRequest;
import ayshirv.com.devoptimizerapi.dto.response.CodeAnalysisResponse;

public interface CodeAnalysisService {
    public CodeAnalysisResponse analyze(CodeAnalysisRequest request);
}
