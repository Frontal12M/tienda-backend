package com.tienda.tienda_backend.ServiceImpl;

import com.tienda.tienda_backend.model.CashMovement;
import com.tienda.tienda_backend.model.CashMovementType;
import com.tienda.tienda_backend.model.CashRegister;
import com.tienda.tienda_backend.model.CashRegisterStatus;
import com.tienda.tienda_backend.model.User;
import com.tienda.tienda_backend.repository.CashMovementRepository;
import com.tienda.tienda_backend.repository.CashRegisterRepository;
import com.tienda.tienda_backend.repository.UserRepository;
import com.tienda.tienda_backend.service.CashMovementService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CashMovementServiceImpl implements CashMovementService {

	private final CashMovementRepository cashMovementRepository;
	private final CashRegisterRepository cashRegisterRepository;
	private final UserRepository userRepository;

	public CashMovementServiceImpl(CashMovementRepository cashMovementRepository,
			CashRegisterRepository cashRegisterRepository, UserRepository userRepository) {
		this.cashMovementRepository = cashMovementRepository;
		this.cashRegisterRepository = cashRegisterRepository;
		this.userRepository = userRepository;
	}

	@Override
	public CashMovement createCashMovement(CashMovement cashMovement) {

		if (cashMovement.getCashRegister() == null || cashMovement.getCashRegister().getId() == null) {
			throw new RuntimeException("Debe enviar una caja válida");
		}

		if (cashMovement.getUser() == null || cashMovement.getUser().getId() == null) {
			throw new RuntimeException("Debe enviar un usuario válido");
		}

		if (cashMovement.getType() == null) {
			throw new RuntimeException("Debe enviar un tipo de movimiento");
		}

		if (cashMovement.getDescription() == null || cashMovement.getDescription().isBlank()) {
			throw new RuntimeException("Debe enviar una descripción");
		}

		if (cashMovement.getAmount() == null || cashMovement.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
			throw new RuntimeException("El monto debe ser mayor a 0");
		}

		CashRegister cashRegister = cashRegisterRepository.findById(cashMovement.getCashRegister().getId())
				.orElseThrow(() -> new RuntimeException("Caja no encontrada"));

		if (cashRegister.getStatus() != CashRegisterStatus.OPEN) {
			throw new RuntimeException("No se pueden registrar movimientos en una caja cerrada");
		}

		User user = userRepository.findById(cashMovement.getUser().getId())
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

		cashMovement.setCashRegister(cashRegister);
		cashMovement.setUser(user);

		updateExpectedAmount(cashRegister, cashMovement);

		cashRegisterRepository.save(cashRegister);

		return cashMovementRepository.save(cashMovement);
	}

	@Override
	public List<CashMovement> getAllCashMovements() {
		return cashMovementRepository.findAll();
	}

	@Override
	public List<CashMovement> getCashMovementsByCashRegister(Long cashRegisterId) {
		return cashMovementRepository.findByCashRegisterId(cashRegisterId);
	}

	@Override
	public List<CashMovement> getCashMovementsByType(CashMovementType type) {
		return cashMovementRepository.findByType(type);
	}

	@Override
	public List<CashMovement> getCashMovementsByUser(Long userId) {
		return cashMovementRepository.findByUserId(userId);
	}

	private void updateExpectedAmount(CashRegister cashRegister, CashMovement cashMovement) {

		BigDecimal currentExpectedAmount = cashRegister.getExpectedAmount();

		if (currentExpectedAmount == null) {
			currentExpectedAmount = BigDecimal.ZERO;
		}

		BigDecimal movementAmount = cashMovement.getAmount();

		if (cashMovement.getType() == CashMovementType.SALE || cashMovement.getType() == CashMovementType.INCOME
				|| cashMovement.getType() == CashMovementType.OPENING) {
			cashRegister.setExpectedAmount(currentExpectedAmount.add(movementAmount));
		}

		if (cashMovement.getType() == CashMovementType.EXPENSE || cashMovement.getType() == CashMovementType.WITHDRAWAL
				|| cashMovement.getType() == CashMovementType.CLOSING) {
			cashRegister.setExpectedAmount(currentExpectedAmount.subtract(movementAmount));
		}
	}
}