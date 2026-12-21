package com.stock.stock_control.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.stock.stock_control.enumerate.UnitOfMeasureType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
	private Long idProduct;
    private String name;
    private String brand;
    private String description;
    private UnitOfMeasureType unitOfMeasure;
    private BigDecimal measure;
    private Integer minimumStock;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
