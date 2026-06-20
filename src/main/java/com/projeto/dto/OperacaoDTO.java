package com.projeto.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record OperacaoDTO(

        @NotBlank(message = "O ticker é obrigatório")
        @Size(max = 10, message = "Ticker deve ter no máximo 10 caracteres")
        String ticker,

        @NotBlank(message = "O tipo da operação é obrigatório")
        @Pattern(
                regexp = "COMPRA|VENDA",
                message = "Tipo deve ser COMPRA ou VENDA"
        )
        String tipoOperacao,

        @NotNull(message = "A quantidade é obrigatória")
        @Positive(message = "A quantidade deve ser maior que zero")
        Integer quantidade,

        @NotNull(message = "O preço unitário é obrigatório")
        @DecimalMin(
                value = "0.01",
                message = "O preço deve ser maior que zero"
        )
        BigDecimal precoUnitario,

        @NotNull(message = "A data da operação é obrigatória")
        LocalDate dataOperacao,

        @NotNull(message = "A carteira é obrigatória")
        Long carteiraId

) {}