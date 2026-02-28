package ayshirv.com.devoptimizerapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CodeAnalysisRequest {

    @NotBlank
    private String code;

    @NotBlank
    private String language;

    private String level;
}