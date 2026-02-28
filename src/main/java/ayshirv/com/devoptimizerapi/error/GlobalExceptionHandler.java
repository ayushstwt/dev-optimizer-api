package ayshirv.com.devoptimizerapi.error;

import ayshirv.com.devoptimizerapi.dto.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AiParsingException.class)
    public ResponseEntity<?> handleAiParsingException(AiParsingException ex) {

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(
                        "AI_RESPONSE_PARSE_ERROR",
                        ex.getMessage()
                ));
    }
}