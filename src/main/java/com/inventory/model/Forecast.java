package com.inventory.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "forecasts")
@Data @NoArgsConstructor @AllArgsConstructor
public class Forecast {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(name = "predicted_stock_needed")
    private Double predictedStockNeeded;

    private LocalDate month;

    @Column(name = "created_at")
    private LocalDate createdAt = LocalDate.now();
}