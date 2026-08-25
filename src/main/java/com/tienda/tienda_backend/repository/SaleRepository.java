package com.tienda.tienda_backend.repository;

import com.tienda.tienda_backend.model.Sale;
import com.tienda.tienda_backend.model.SaleStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {

    @Override
    @EntityGraph(attributePaths = {"details", "details.product", "details.product.category", "user"})
    List<Sale> findAll();

    @Override
    @EntityGraph(attributePaths = {"details", "details.product", "details.product.category", "user"})
    Optional<Sale> findById(Long id);

    @EntityGraph(attributePaths = {"details", "details.product", "details.product.category", "user"})
    Optional<Sale> findByFolio(String folio);

    boolean existsByFolio(String folio);

    @EntityGraph(attributePaths = {"details", "details.product", "details.product.category", "user"})
    List<Sale> findByStatus(SaleStatus status);

    @EntityGraph(attributePaths = {"details", "details.product", "details.product.category", "user"})
    List<Sale> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);

    @EntityGraph(attributePaths = {"details", "details.product", "details.product.category", "user"})
    List<Sale> findByUserId(Long userId);
}