package com.tienda.tienda_backend.dto;

import com.tienda.tienda_backend.model.PaymentMethod;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class SaleRequest {

    private Long userId;

    private BigDecimal amountReceived;

    private PaymentMethod paymentMethod;

    private List<SaleDetailRequest> details;
}