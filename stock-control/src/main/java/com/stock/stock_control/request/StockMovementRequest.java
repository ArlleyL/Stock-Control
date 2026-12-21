package com.stock.stock_control.request;


import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StockMovementRequest {

    @NotNull(message = "A quantidade é obrigatória")
    @Positive(message="A quantidade deve ser maior que zero")
    @Max(value=999, message="Limite de digitos atingidos")
    private Integer quantity;


}
