package com.stock.stock_control.request;


import java.math.BigDecimal;

import com.stock.stock_control.enumerate.StockMovimentType;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StockMovementRequest {

    @NotNull(message = "O tipo de movimentação é obrigatório")
    private StockMovimentType movementType;

    @NotNull(message = "A quantidade é obrigatória")
    @DecimalMin(value = "0.001", message = "A quantidade deve ser maior que zero")
    @Digits(integer = 3, fraction = 0, message = "A quantidade possui formato inválido")
    private BigDecimal quantity;


}
