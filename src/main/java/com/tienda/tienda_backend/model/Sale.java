package com.tienda.tienda_backend.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sales")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Folio o número de venta
    @Column(nullable = false, unique = true, length = 50)
    private String folio;

    // Total de la venta
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    // Monto recibido del cliente
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amountReceived;

    // Cambio entregado al cliente
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal changeAmount;

    // Método de pago
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod paymentMethod;

    // Estado de la venta
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SaleStatus status;

    // Fecha de la venta
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Usuario que registró la venta
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Una venta puede tener muchos detalles
    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @Builder.Default
    private List<SaleDetail> details = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (this.status == null) {
            this.status = SaleStatus.COMPLETED;
        }

        if (this.paymentMethod == null) {
            this.paymentMethod = PaymentMethod.CASH;
        }

        this.createdAt = LocalDateTime.now();
    }
}