package com.stock.stock_control.request;

import java.math.BigDecimal;

import com.stock.stock_control.enumerate.UnitOfMeasureType;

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

    @NotNull(message = "A unidade de medida é obrigatória")
    private UnitOfMeasureType unitOfMeasure;
    
    @NotNull(message = "a medida do produto é obrigatório")
    @Digits(integer = 3, fraction = 2, message = "formato de número inválido")
    private BigDecimal measure;

    @NotNull(message = "O estoque mínimo é obrigatório")
    @Positive(message="O número deve ser positivo")
    @Max(value=99999, message="valor máximo atingido")
    private Integer minimumStock;

}
