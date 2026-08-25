package com.tienda.tienda_backend.repository;

import com.tienda.tienda_backend.model.InventoryMovement;
import com.tienda.tienda_backend.model.InventoryMovementType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryMovementRepository extends JpaRepository<InventoryMovement, Long> {

    @Override
    @EntityGraph(attributePaths = {"product", "product.category", "user", "sale"})
    List<InventoryMovement> findAll();

    @EntityGraph(attributePaths = {"product", "product.category", "user", "sale"})
    List<InventoryMovement> findByProductId(Long productId);

    @EntityGraph(attributePaths = {"product", "product.category", "user", "sale"})
    List<InventoryMovement> findByType(InventoryMovementType type);

    @EntityGraph(attributePaths = {"product", "product.category", "user", "sale"})
    List<InventoryMovement> findByUserId(Long userId);

    @EntityGraph(attributePaths = {"product", "product.category", "user", "sale"})
    List<InventoryMovement> findBySaleId(Long saleId);
}