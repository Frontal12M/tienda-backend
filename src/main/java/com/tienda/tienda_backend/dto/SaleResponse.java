package com.tienda.tienda_backend.dto;

import com.tienda.tienda_backend.model.PaymentMethod;
import com.tienda.tienda_backend.model.SaleStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class SaleResponse {

    private Long id;

    private String folio;

    private BigDecimal total;

    private BigDecimal amountReceived;

    private BigDecimal changeAmount;

    private PaymentMethod paymentMethod;

    private SaleStatus status;

    private LocalDateTime createdAt;

    private Long userId;

    private String userName;

    private List<SaleDetailResponse> details;
}