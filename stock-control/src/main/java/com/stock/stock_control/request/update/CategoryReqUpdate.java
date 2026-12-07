package com.stock.stock_control.request.update;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryReqUpdate {

	@Size(min = 3, message="O nome da categoria deve ter no mínimo 3 caracteres")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
    private String name;
	
    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
    private String description;
}
