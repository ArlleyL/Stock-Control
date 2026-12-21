package com.stock.stock_control.request.update;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductReqUpdate {

	    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
	    private String description;
	    
	    @Digits(integer = 3, fraction = 2, message = "formato de número inválido")
	    private BigDecimal measure;

	    @Positive(message="O número deve ser positivo")
	    @Max(value=99999, message="valor máximo atingido")
	    private Integer minimumStock;
}
