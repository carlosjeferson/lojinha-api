package com.lojinha.app.common.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ValidationErrorResponse(
        LocalDateTime timestamp,
        int status,
        String erro,
        List<ValidationFieldError> campos
) {
}