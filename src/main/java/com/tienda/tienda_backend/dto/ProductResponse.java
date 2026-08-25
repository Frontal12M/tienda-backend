package com.tienda.tienda_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class ProductResponse {

    private Long id;

    private String name;

    private String description;

    private String barcode;

    private BigDecimal purchasePrice;

    private BigDecimal salePrice;

    private Integer stock;

    private Integer minimumStock;

    private Boolean active;

    private LocalDateTime createdAt;

    private Long categoryId;

    private String categoryName;
}