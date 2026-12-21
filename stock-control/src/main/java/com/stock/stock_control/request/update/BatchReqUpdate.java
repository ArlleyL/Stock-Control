package com.stock.stock_control.request.update;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BatchReqUpdate {

    @Size(max = 50, message = "O número do lote deve ter no máximo 50 caracteres")
    private String batchNumber;

    @FutureOrPresent(message = "A data de validade não pode estar no passado")
    private LocalDate expirationDate;

    private LocalDateTime receivedAt;

}
