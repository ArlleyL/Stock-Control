package com.stock.stock_control.response;

import java.time.LocalDateTime;

import com.stock.stock_control.enumerate.UserRole;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
	private Long idUser;
    private String username;
    //private String email;
    private UserRole role;
    private Boolean active;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
