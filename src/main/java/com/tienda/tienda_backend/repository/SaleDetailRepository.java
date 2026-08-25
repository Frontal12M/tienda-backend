package com.tienda.tienda_backend.repository;

import com.tienda.tienda_backend.model.SaleDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SaleDetailRepository extends JpaRepository<SaleDetail, Long> {

    List<SaleDetail> findBySaleId(Long saleId);

    List<SaleDetail> findByProductId(Long productId);
}