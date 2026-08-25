package com.tienda.tienda_backend.dto;

import com.tienda.tienda_backend.model.CashMovementType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class CashMovementResponse {

    private Long id;

    private CashMovementType type;

    private String description;

    private BigDecimal amount;

    private LocalDateTime createdAt;

    private Long cashRegisterId;

    private Long userId;

    private String userName;

    private Long saleId;

    private String saleFolio;
}