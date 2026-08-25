package com.tienda.tienda_backend.service;


import com.tienda.tienda_backend.model.CashMovement;
import com.tienda.tienda_backend.model.CashMovementType;

import java.util.List;

public interface CashMovementService {

    CashMovement createCashMovement(CashMovement cashMovement);

    List<CashMovement> getAllCashMovements();

    List<CashMovement> getCashMovementsByCashRegister(Long cashRegisterId);

    List<CashMovement> getCashMovementsByType(CashMovementType type);

    List<CashMovement> getCashMovementsByUser(Long userId);
}