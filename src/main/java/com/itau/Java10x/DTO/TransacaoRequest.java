package com.itau.Java10x.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@AllArgsConstructor
public class TransacaoRequest {
    @NotNull
    @PositiveOrZero
    private BigDecimal valor;

    @NotNull
    @PastOrPresent
    private OffsetDateTime dataHora;
}
