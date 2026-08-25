package com.tienda.tienda_backend.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre del producto
    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 2, max = 150, message = "El nombre del producto debe tener entre 2 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String name;

    // Descripción opcional
    @Size(max = 255, message = "La descripción no debe superar los 255 caracteres")
    @Column(length = 255)
    private String description;

    // Código de barras o código interno del producto
    @Size(max = 100, message = "El código de barras no debe superar los 100 caracteres")
    @Column(unique = true, length = 100)
    private String barcode;

    // Precio de compra
    @NotNull(message = "El precio de compra es obligatorio")
    @PositiveOrZero(message = "El precio de compra debe ser igual o mayor a 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal purchasePrice;

    // Precio de venta
    @NotNull(message = "El precio de venta es obligatorio")
    @Positive(message = "El precio de venta debe ser mayor a 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal salePrice;

    // Stock actual
    @PositiveOrZero(message = "El stock no puede ser negativo")
    @Column(nullable = false)
    private Integer stock;

    // Stock mínimo para alertas
    @PositiveOrZero(message = "El stock mínimo no puede ser negativo")
    @Column(nullable = false)
    private Integer minimumStock;

    // Producto activo o inactivo
    @Column(nullable = false)
    private Boolean active;

    // Fecha de creación
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Muchos productos pueden pertenecer a una categoría
    @NotNull(message = "La categoría es obligatoria")
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @PrePersist
    public void prePersist() {
        if (this.active == null) {
            this.active = true;
        }

        if (this.stock == null) {
            this.stock = 0;
        }

        if (this.minimumStock == null) {
            this.minimumStock = 5;
        }

        this.createdAt = LocalDateTime.now();
    }
}