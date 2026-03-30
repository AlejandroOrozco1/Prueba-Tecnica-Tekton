package org.project.tempo.tempo.infrastructure.transaction.adapter.in.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

import java.time.LocalDateTime;

public record EditTransactionRequest(
        @NotNull(message = "El monto no puede ser nulo")
        @Min(value = 0, message = "El monto no puede ser menor a 0")
        int amount,
        @NotEmpty(message = "El giro o comercio no puede estar vacío")
        @NotNull(message = "El giro o comercio no puede ser nulo")
        String transactionTrade,
        @NotEmpty(message = "El nombre del tenpista no puede estar vacío")
        @NotNull(message = "El nombre del tenpista no puede ser nulo")
        String nameTempista,
        @NotNull(message = "La fecha de transacción no puede ser nula")
        @Past(message = "La fecha no puede ser posterior a la fecha y hora actuales")
        LocalDateTime transactionDate
) {
}
