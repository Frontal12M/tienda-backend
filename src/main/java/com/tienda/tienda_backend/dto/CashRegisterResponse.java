package com.tienda.tienda_backend.dto;


import com.tienda.tienda_backend.model.CashRegisterStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class CashRegisterResponse {

    private Long id;

    private BigDecimal openingAmount;

    private BigDecimal expectedAmount;

    private BigDecimal closingAmount;

    private BigDecimal difference;

    private CashRegisterStatus status;

    private LocalDateTime openedAt;

    private LocalDateTime closedAt;

    private Long openedByUserId;

    private String openedByUserName;

    private Long closedByUserId;

    private String closedByUserName;
}