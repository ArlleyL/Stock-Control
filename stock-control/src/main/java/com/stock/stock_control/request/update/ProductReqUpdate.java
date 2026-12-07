package com.stock.stock_control.request.update;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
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

	    @DecimalMin(value = "0.000", message = "O estoque mínimo não pode ser negativo")
	    @Digits(integer = 9, fraction = 3, message = "O estoque mínimo possui formato inválido")
	    private BigDecimal minimumStock;
}
