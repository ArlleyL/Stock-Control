package com.stock.stock_control.model;


import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "batches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Batch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBatch;

    @Column(name = "batch_number", nullable = false, length = 50)
    private String batchNumber;
    
    @Column(name = "expiration_date", nullable=false)
    private LocalDate expirationDate;
    
    @Column(name = "quantity_currenty", precision = 5)
    private Integer quantityCurrenty = 0;
    
    @Column(name = "received_at")
    private LocalDateTime receivedAt;

    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "update_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    @PreUpdate
    protected void onUpdate() {
    	updatedAt = LocalDateTime.now();
    }
}
