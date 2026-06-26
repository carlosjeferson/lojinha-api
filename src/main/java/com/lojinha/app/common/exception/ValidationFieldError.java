package com.lojinha.app.common.exception;

public record ValidationFieldError(
        String campo,
        String mensagem
) {
}