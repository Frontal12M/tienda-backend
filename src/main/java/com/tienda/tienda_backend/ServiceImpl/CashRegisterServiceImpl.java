package com.tienda.tienda_backend.ServiceImpl;

import com.tienda.tienda_backend.dto.CloseCashRegisterRequest;
import com.tienda.tienda_backend.dto.OpenCashRegisterRequest;
import com.tienda.tienda_backend.model.CashRegister;
import com.tienda.tienda_backend.model.CashRegisterStatus;
import com.tienda.tienda_backend.model.User;
import com.tienda.tienda_backend.repository.CashRegisterRepository;
import com.tienda.tienda_backend.repository.UserRepository;
import com.tienda.tienda_backend.service.CashRegisterService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CashRegisterServiceImpl implements CashRegisterService {

    private final CashRegisterRepository cashRegisterRepository;
    private final UserRepository userRepository;

    public CashRegisterServiceImpl(CashRegisterRepository cashRegisterRepository,
                                   UserRepository userRepository) {
        this.cashRegisterRepository = cashRegisterRepository;
        this.userRepository = userRepository;
    }

    @Override
    public CashRegister openCashRegister(OpenCashRegisterRequest request) {

        if (cashRegisterRepository.existsByStatus(CashRegisterStatus.OPEN)) {
            throw new RuntimeException("Ya existe una caja abierta");
        }

        if (request.getOpeningAmount() == null || request.getOpeningAmount().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("El monto inicial no puede ser nulo ni negativo");
        }

        User user = null;

        if (request.getUserId() != null) {
            user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        }

        CashRegister cashRegister = CashRegister.builder()
                .openingAmount(request.getOpeningAmount())
                .expectedAmount(request.getOpeningAmount())
                .status(CashRegisterStatus.OPEN)
                .openedBy(user)
                .build();

        return cashRegisterRepository.save(cashRegister);
    }

    @Override
    public List<CashRegister> getAllCashRegisters() {
        return cashRegisterRepository.findAll();
    }

    @Override
    public CashRegister getCashRegisterById(Long id) {
        return cashRegisterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Caja no encontrada"));
    }

    @Override
    public CashRegister getOpenCashRegister() {
        return cashRegisterRepository.findByStatus(CashRegisterStatus.OPEN)
                .orElseThrow(() -> new RuntimeException("No hay caja abierta"));
    }

    @Override
    public CashRegister closeCashRegister(Long id, CloseCashRegisterRequest request) {

        CashRegister cashRegister = getCashRegisterById(id);

        if (cashRegister.getStatus() == CashRegisterStatus.CLOSED) {
            throw new RuntimeException("La caja ya está cerrada");
        }

        if (request.getClosingAmount() == null || request.getClosingAmount().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("El monto de cierre no puede ser nulo ni negativo");
        }

        User user = null;

        if (request.getUserId() != null) {
            user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        }

        cashRegister.setClosingAmount(request.getClosingAmount());
        cashRegister.setDifference(request.getClosingAmount().subtract(cashRegister.getExpectedAmount()));
        cashRegister.setStatus(CashRegisterStatus.CLOSED);
        cashRegister.setClosedAt(LocalDateTime.now());
        cashRegister.setClosedBy(user);

        return cashRegisterRepository.save(cashRegister);
    }
}