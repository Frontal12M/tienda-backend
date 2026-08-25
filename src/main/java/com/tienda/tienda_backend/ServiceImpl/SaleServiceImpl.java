package com.tienda.tienda_backend.ServiceImpl;

import com.tienda.tienda_backend.dto.SaleDetailRequest;
import com.tienda.tienda_backend.dto.SaleRequest;
import com.tienda.tienda_backend.model.*;
import com.tienda.tienda_backend.repository.InventoryMovementRepository;
import com.tienda.tienda_backend.repository.ProductRepository;
import com.tienda.tienda_backend.repository.SaleRepository;
import com.tienda.tienda_backend.repository.UserRepository;
import com.tienda.tienda_backend.service.SaleService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.tienda.tienda_backend.repository.CashRegisterRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SaleServiceImpl implements SaleService {

	private final SaleRepository saleRepository;
	private final ProductRepository productRepository;
	private final UserRepository userRepository;
	private final InventoryMovementRepository inventoryMovementRepository;
	private final CashRegisterRepository cashRegisterRepository;

	public SaleServiceImpl(
	        SaleRepository saleRepository,
	        ProductRepository productRepository,
	        UserRepository userRepository,
	        InventoryMovementRepository inventoryMovementRepository,
	        CashRegisterRepository cashRegisterRepository
	) {
	    this.saleRepository = saleRepository;
	    this.productRepository = productRepository;
	    this.userRepository = userRepository;
	    this.inventoryMovementRepository = inventoryMovementRepository;
	    this.cashRegisterRepository = cashRegisterRepository;
	}

	@Override
	@Transactional
	public Sale createSale(SaleRequest request) {
		
		CashRegister openCashRegister = cashRegisterRepository
		        .findByStatus(CashRegisterStatus.OPEN)
		        .orElseThrow(() -> new RuntimeException(
		                "No se puede registrar la venta porque no hay una caja abierta."
		        ));

		if (request.getDetails() == null || request.getDetails().isEmpty()) {
			throw new RuntimeException("La venta debe tener al menos un producto");
		}

		if (request.getAmountReceived() == null) {
			throw new RuntimeException("Debe ingresar el monto recibido");
		}

		Sale sale = Sale.builder().folio(generateFolio()).total(BigDecimal.ZERO)
				.amountReceived(request.getAmountReceived()).changeAmount(BigDecimal.ZERO)
				.paymentMethod(request.getPaymentMethod() != null ? request.getPaymentMethod() : PaymentMethod.CASH)
				.status(SaleStatus.COMPLETED).build();

		if (request.getUserId() != null) {
			User user = userRepository.findById(request.getUserId())
					.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
			sale.setUser(user);
		}

		BigDecimal total = BigDecimal.ZERO;

		for (SaleDetailRequest detailRequest : request.getDetails()) {

			Product product = productRepository.findById(detailRequest.getProductId())
					.orElseThrow(() -> new RuntimeException("Producto no encontrado"));

			if (!Boolean.TRUE.equals(product.getActive())) {
				throw new RuntimeException("El producto " + product.getName() + " está inactivo");
			}

			if (detailRequest.getQuantity() == null || detailRequest.getQuantity() <= 0) {
				throw new RuntimeException("La cantidad debe ser mayor a cero");
			}

			if (product.getStock() < detailRequest.getQuantity()) {
				throw new RuntimeException("Stock insuficiente para el producto: " + product.getName());
			}

			BigDecimal unitPrice = product.getSalePrice();
			BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(detailRequest.getQuantity()));

			SaleDetail saleDetail = SaleDetail.builder().product(product).quantity(detailRequest.getQuantity())
					.unitPrice(unitPrice).subtotal(subtotal).sale(sale).build();

			sale.getDetails().add(saleDetail);

			Integer previousStock = product.getStock();
			Integer newStock = previousStock - detailRequest.getQuantity();

			product.setStock(newStock);
			productRepository.save(product);

			InventoryMovement inventoryMovement = InventoryMovement.builder().type(InventoryMovementType.SALE)
					.quantity(detailRequest.getQuantity()).previousStock(previousStock).newStock(newStock)
					.reason("Salida por venta").product(product).user(sale.getUser()).sale(sale).build();

			inventoryMovementRepository.save(inventoryMovement);

			total = total.add(subtotal);
		}

		if (request.getAmountReceived().compareTo(total) < 0) {
			throw new RuntimeException("El monto recibido no puede ser menor al total de la venta");
		}

		sale.setTotal(total);
		sale.setChangeAmount(request.getAmountReceived().subtract(total));

		if (sale.getPaymentMethod() == PaymentMethod.CASH) {
		    BigDecimal expectedAmount = openCashRegister.getExpectedAmount() != null
		            ? openCashRegister.getExpectedAmount()
		            : openCashRegister.getOpeningAmount();

		    openCashRegister.setExpectedAmount(expectedAmount.add(total));
		    cashRegisterRepository.save(openCashRegister);
		}

		return saleRepository.save(sale);
	}

	@Override
	public List<Sale> getAllSales() {
		return saleRepository.findAll();
	}

	@Override
	public Sale getSaleById(Long id) {
		return saleRepository.findById(id).orElseThrow(() -> new RuntimeException("Venta no encontrada"));
	}

	@Override
	public Sale getSaleByFolio(String folio) {
		return saleRepository.findByFolio(folio)
				.orElseThrow(() -> new RuntimeException("Venta no encontrada con ese folio"));
	}

	@Override
	public List<Sale> getSalesByStatus(SaleStatus status) {
		return saleRepository.findByStatus(status);
	}

	@Override
	public List<Sale> getSalesByUserId(Long userId) {
		return saleRepository.findByUserId(userId);
	}

	@Override
	public List<Sale> getSalesByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
		return saleRepository.findByCreatedAtBetween(startDate, endDate);
	}

	@Override
	@Transactional
	public Sale cancelSale(Long id) {

		Sale sale = getSaleById(id);

		if (sale.getStatus() == SaleStatus.CANCELLED) {
			throw new RuntimeException("La venta ya está cancelada");
		}

		sale.setStatus(SaleStatus.CANCELLED);

		for (SaleDetail detail : sale.getDetails()) {

			Product product = detail.getProduct();

			Integer previousStock = product.getStock();
			Integer newStock = previousStock + detail.getQuantity();

			product.setStock(newStock);
			productRepository.save(product);

			InventoryMovement inventoryMovement = InventoryMovement.builder().type(InventoryMovementType.RETURN)
					.quantity(detail.getQuantity()).previousStock(previousStock).newStock(newStock)
					.reason("Devolución por cancelación de venta").product(product).user(sale.getUser()).sale(sale)
					.build();

			inventoryMovementRepository.save(inventoryMovement);
		}

		return saleRepository.save(sale);
	}

	private String generateFolio() {
		return "SALE-" + System.currentTimeMillis();
	}
}