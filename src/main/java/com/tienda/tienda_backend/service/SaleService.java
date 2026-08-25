package com.tienda.tienda_backend.service;

import com.tienda.tienda_backend.dto.SaleRequest;
import com.tienda.tienda_backend.model.Sale;
import com.tienda.tienda_backend.model.SaleStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface SaleService {

    Sale createSale(SaleRequest request);

    List<Sale> getAllSales();

    Sale getSaleById(Long id);

    Sale getSaleByFolio(String folio);

    List<Sale> getSalesByStatus(SaleStatus status);

    List<Sale> getSalesByUserId(Long userId);

    List<Sale> getSalesByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    Sale cancelSale(Long id);
}