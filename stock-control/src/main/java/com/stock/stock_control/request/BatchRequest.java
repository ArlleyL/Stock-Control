package com.stock.stock_control.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BatchRequest {

    @NotBlank(message = "O número do lote é obrigatório")
    @Size(max = 50, message = "O número do lote deve ter no máximo 50 caracteres")
    private String batchNumber;

    @NotNull(message = "A quantidade recebida é obrigatória")
    @DecimalMin(value = "0.001", message = "A quantidade recebida deve ser maior que zero")
    @Digits(integer = 9, fraction = 3, message = "A quantidade possui formato inválido")
    private BigDecimal quantityReceived;

    @FutureOrPresent(message = "A data de validade não pode estar no passado")
    @NotNull(message = "A data de validade não pode ser nulo")
    private LocalDate expirationDate;

    @FutureOrPresent(message = "A data não pode estar no passado")
    private LocalDateTime receivedAt;

}
