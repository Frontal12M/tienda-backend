package com.tienda.tienda_backend.dto;

import com.tienda.tienda_backend.model.InventoryMovementType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class InventoryMovementResponse {

    private Long id;

    private InventoryMovementType type;

    private Integer quantity;

    private Integer previousStock;

    private Integer newStock;

    private String reason;

    private LocalDateTime createdAt;

    private Long productId;

    private String productName;

    private Long userId;

    private String userName;

    private Long saleId;

    private String saleFolio;
}