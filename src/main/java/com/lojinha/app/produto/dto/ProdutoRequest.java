package com.lojinha.app.produto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProdutoRequest(

        @NotBlank(message = "Nome é Obrigatório")
        String nome,

        @NotNull(message = "Preço é Obrigatório")
        @Positive(message = "Preço deve ser maior que zero")
        BigDecimal preco

) {
}
