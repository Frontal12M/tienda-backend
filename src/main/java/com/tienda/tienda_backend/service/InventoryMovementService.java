package com.tienda.tienda_backend.service;


import com.tienda.tienda_backend.dto.InventoryMovementRequest;
import com.tienda.tienda_backend.model.InventoryMovement;
import com.tienda.tienda_backend.model.InventoryMovementType;

import java.util.List;

public interface InventoryMovementService {

    List<InventoryMovement> getAllInventoryMovements();

    InventoryMovement getInventoryMovementById(Long id);

    List<InventoryMovement> getInventoryMovementsByProductId(Long productId);

    List<InventoryMovement> getInventoryMovementsByType(InventoryMovementType type);

    List<InventoryMovement> getInventoryMovementsByUserId(Long userId);

    List<InventoryMovement> getInventoryMovementsBySaleId(Long saleId);
    InventoryMovement createInventoryMovement(InventoryMovementRequest request);
}