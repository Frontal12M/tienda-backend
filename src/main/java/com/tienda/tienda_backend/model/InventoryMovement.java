package com.tienda.tienda_backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_movements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tipo de movimiento de inventario
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InventoryMovementType type;

    // Cantidad movida
    @Column(nullable = false)
    private Integer quantity;

    // Stock antes del movimiento
    @Column(nullable = false)
    private Integer previousStock;

    // Stock después del movimiento
    @Column(nullable = false)
    private Integer newStock;

    // Motivo del movimiento
    @Column(nullable = false, length = 255)
    private String reason;

    // Fecha del movimiento
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Producto afectado
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Usuario que registró el movimiento
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Venta relacionada, solo si la salida fue por venta
    @ManyToOne
    @JoinColumn(name = "sale_id")
    private Sale sale;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}