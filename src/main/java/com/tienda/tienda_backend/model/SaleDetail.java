package com.tienda.tienda_backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "sale_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Cantidad vendida
    @Column(nullable = false)
    private Integer quantity;

    // Precio unitario al momento de la venta
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    // Subtotal: cantidad * precio unitario
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    // Venta a la que pertenece este detalle
    @ManyToOne
    @JoinColumn(name = "sale_id", nullable = false)
    @JsonBackReference
    private Sale sale;

    // Producto vendido
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}