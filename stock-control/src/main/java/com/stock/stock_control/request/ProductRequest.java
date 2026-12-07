package com.stock.stock_control.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    @NotBlank(message = "O nome do produto é obrigatório")
    @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres")
    private String name;

    @Size(max = 100, message = "A marca deve ter no máximo 100 caracteres")
    private String brand;

    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
    private String description;

    @NotBlank(message = "A unidade de medida é obrigatória")
    @Size(max = 20, message = "A unidade de medida deve ter no máximo 20 caracteres")
    private String unitOfMeasure;
    
    @NotNull(message = "a medida do produto é obrigatório")
    @Digits(integer = 3, fraction = 2, message = "formato de número inválido")
    private BigDecimal measure;

    @NotNull(message = "O estoque mínimo é obrigatório")
    @DecimalMin(value = "0.000", message = "O estoque mínimo não pode ser negativo")
    @Digits(integer = 9, fraction = 3, message = "O estoque mínimo possui formato inválido")
    private BigDecimal minimumStock;

}
