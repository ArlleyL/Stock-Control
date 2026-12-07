package com.stock.stock_control.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.stock.stock_control.model.Product;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BatchResponse {
	 	private Long idBatch;
	    private String batchNumber;
	    private LocalDate expirationDate;
	    private BigDecimal quantityReceived;
	    private BigDecimal quantityCurrenty;
	    private LocalDateTime receivedAt;
	    private Boolean active;
	    private Product product;
	    private LocalDateTime createdAt;
}
