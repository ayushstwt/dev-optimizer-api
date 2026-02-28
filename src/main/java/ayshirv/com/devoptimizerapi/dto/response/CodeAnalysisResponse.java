package ayshirv.com.devoptimizerapi.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CodeAnalysisResponse {

    private String explanation;

    private String timeComplexity;

    private String spaceComplexity;

    private List<String> improvements;

    private List<String> cleanCodeSuggestions;
}
