package com.stock.stock_control.request;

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

    @FutureOrPresent(message = "A data de validade não pode estar no passado")
    @NotNull(message = "A data de validade não pode ser nulo")
    private LocalDate expirationDate;

    private LocalDateTime receivedAt;

}
