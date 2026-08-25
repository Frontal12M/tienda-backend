package com.tienda.tienda_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cash_registers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CashRegister {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Dinero con el que se abrió la caja
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal openingAmount;

    // Dinero esperado al cierre
    @Column(precision = 10, scale = 2)
    private BigDecimal expectedAmount;

    // Dinero real contado al cierre
    @Column(precision = 10, scale = 2)
    private BigDecimal closingAmount;

    // Diferencia entre dinero esperado y dinero real
    @Column(precision = 10, scale = 2)
    private BigDecimal difference;

    // Estado de la caja
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CashRegisterStatus status;

    // Fecha de apertura
    @Column(nullable = false, updatable = false)
    private LocalDateTime openedAt;

    // Fecha de cierre
    private LocalDateTime closedAt;

    // Usuario que abrió la caja
    @ManyToOne
    @JoinColumn(name = "opened_by_user_id")
    private User openedBy;

    // Usuario que cerró la caja
    @ManyToOne
    @JoinColumn(name = "closed_by_user_id")
    private User closedBy;

    // Una caja puede tener muchos movimientos
    @JsonIgnore
    @OneToMany(mappedBy = "cashRegister", cascade = CascadeType.ALL)
    @Builder.Default
    private List<CashMovement> movements = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (this.status == null) {
            this.status = CashRegisterStatus.OPEN;
        }

        if (this.expectedAmount == null) {
            this.expectedAmount = this.openingAmount;
        }

        this.openedAt = LocalDateTime.now();
    }
} 