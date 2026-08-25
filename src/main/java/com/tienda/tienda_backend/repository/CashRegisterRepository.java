package com.tienda.tienda_backend.repository;

import com.tienda.tienda_backend.model.CashRegister;
import com.tienda.tienda_backend.model.CashRegisterStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CashRegisterRepository extends JpaRepository<CashRegister, Long> {

    Optional<CashRegister> findByStatus(CashRegisterStatus status);

    boolean existsByStatus(CashRegisterStatus status);
}