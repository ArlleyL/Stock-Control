package com.stock.stock_control.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.stock.stock_control.enumerate.StockMovimentType;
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
public class StockMovimentResponse {
	 	private Long idStockMoviment;
	    private StockMovimentType movementType;
	    private BigDecimal quantity;
	    private LocalDateTime createdAt;
	    private Batch batch;
	    private User user;
}
