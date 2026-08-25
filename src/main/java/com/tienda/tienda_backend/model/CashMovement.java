package com.tienda.tienda_backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cash_movements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CashMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tipo de movimiento
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CashMovementType type;

    // Descripción del movimiento
    @Column(nullable = false, length = 255)
    private String description;

    // Monto del movimiento
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    // Fecha del movimiento
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Caja a la que pertenece el movimiento
    @ManyToOne
    @JoinColumn(name = "cash_register_id", nullable = false)
    @JsonBackReference
    private CashRegister cashRegister;

    // Usuario que registró el movimiento
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Venta relacionada, solo si el movimiento viene de una venta
    @OneToOne
    @JoinColumn(name = "sale_id")
    private Sale sale;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}