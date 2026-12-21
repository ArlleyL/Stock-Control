package com.stock.stock_control.response;

import java.time.LocalDateTime;

import com.stock.stock_control.enumerate.StockMovementType;
import com.stock.stock_control.model.Batch;
import com.stock.stock_control.model.User;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StockMovementResponse {
	 	private Long idStockMoviment;
	    private StockMovementType movementType;
	    private Integer quantity;
	    private LocalDateTime createdAt;
	    private Batch batch;
	    private User user;
}
