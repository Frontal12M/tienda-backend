package com.tienda.tienda_backend.repository;

import com.tienda.tienda_backend.model.CashMovement;
import com.tienda.tienda_backend.model.CashMovementType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CashMovementRepository extends JpaRepository<CashMovement, Long> {

    List<CashMovement> findByCashRegisterId(Long cashRegisterId);

    List<CashMovement> findByType(CashMovementType type);

    List<CashMovement> findByUserId(Long userId);
}