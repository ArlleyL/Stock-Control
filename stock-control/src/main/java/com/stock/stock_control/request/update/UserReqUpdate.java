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
public class UserReqUpdate {
	
	    @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres")
	    private String username;

	    @Size(min = 8, max = 72, message = "A senha deve ter entre 8 e 72 caracteres")
	    private String password;
}
