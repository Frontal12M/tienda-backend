package com.tienda.tienda_backend.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaleDetailRequest {

    private Long productId;

    private Integer quantity;
}