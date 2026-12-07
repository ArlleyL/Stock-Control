package com.stock.stock_control.model;



import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.stock.stock_control.enumerate.StockMovimentType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stock_movements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StockMoviment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idStockMoviment;

    @Enumerated(EnumType.STRING)
    @Column(name = "movement_type", nullable = false, length = 20)
    private StockMovimentType movementType;

    @Column(name = "quantity", nullable = false, precision = 3)
    private BigDecimal quantity;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batch_id", nullable = false)
    private Batch batch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
