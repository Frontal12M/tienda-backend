package com.tienda.tienda_backend.service;

import com.tienda.tienda_backend.dto.CloseCashRegisterRequest;
import com.tienda.tienda_backend.dto.OpenCashRegisterRequest;
import com.tienda.tienda_backend.model.CashRegister;

import java.util.List;

public interface CashRegisterService {

    CashRegister openCashRegister(OpenCashRegisterRequest request);

    List<CashRegister> getAllCashRegisters();

    CashRegister getCashRegisterById(Long id);

    CashRegister getOpenCashRegister();

    CashRegister closeCashRegister(Long id, CloseCashRegisterRequest request);
}
