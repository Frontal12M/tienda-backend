package com.tienda.tienda_backend.ServiceImpl;


import com.tienda.tienda_backend.model.CashRegister;
import com.tienda.tienda_backend.model.CashRegisterStatus;
import com.tienda.tienda_backend.model.Sale;
import com.tienda.tienda_backend.model.SaleStatus;
import com.tienda.tienda_backend.repository.*;
import com.tienda.tienda_backend.service.ReportService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final SaleRepository saleRepository;
    private final InventoryMovementRepository inventoryMovementRepository;
    private final CashRegisterRepository cashRegisterRepository;
    private final CashMovementRepository cashMovementRepository;

    public ReportServiceImpl(
            CategoryRepository categoryRepository,
            ProductRepository productRepository,
            UserRepository userRepository,
            SaleRepository saleRepository,
            InventoryMovementRepository inventoryMovementRepository,
            CashRegisterRepository cashRegisterRepository,
            CashMovementRepository cashMovementRepository
    ) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.saleRepository = saleRepository;
        this.inventoryMovementRepository = inventoryMovementRepository;
        this.cashRegisterRepository = cashRegisterRepository;
        this.cashMovementRepository = cashMovementRepository;
    }

    @Override
    public Map<String, Object> getDashboardSummary() {

        Map<String, Object> summary = new HashMap<>();

        List<Sale> sales = saleRepository.findAll()
                .stream()
                .filter(sale -> sale.getStatus() == SaleStatus.COMPLETED)
                .toList();

        BigDecimal totalRevenue = sales.stream()
                .map(Sale::getTotal)
                .filter(total -> total != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        LocalDate today = LocalDate.now();

        List<Sale> todaySales = sales.stream()
                .filter(sale -> sale.getCreatedAt() != null)
                .filter(sale -> sale.getCreatedAt().toLocalDate().isEqual(today))
                .toList();

        BigDecimal todayRevenue = todaySales.stream()
                .map(Sale::getTotal)
                .filter(total -> total != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        CashRegister openCashRegister = cashRegisterRepository.findByStatus(CashRegisterStatus.OPEN)
                .orElse(null);

        summary.put("totalCategories", categoryRepository.count());
        summary.put("totalProducts", productRepository.count());
        summary.put("totalUsers", userRepository.count());

        summary.put("totalSales", sales.size());
        summary.put("totalRevenue", totalRevenue);

        summary.put("todaySales", todaySales.size());
        summary.put("todayRevenue", todayRevenue);

        summary.put("totalInventoryMovements", inventoryMovementRepository.count());
        summary.put("totalCashMovements", cashMovementRepository.count());

        summary.put("hasOpenCashRegister", openCashRegister != null);
        summary.put("openCashRegister", openCashRegister);

        if (openCashRegister != null) {
            summary.put("cashRegisterExpectedAmount", openCashRegister.getExpectedAmount());
            summary.put("cashRegisterOpeningAmount", openCashRegister.getOpeningAmount());
            summary.put("cashRegisterStatus", openCashRegister.getStatus());
        } else {
            summary.put("cashRegisterExpectedAmount", BigDecimal.ZERO);
            summary.put("cashRegisterOpeningAmount", BigDecimal.ZERO);
            summary.put("cashRegisterStatus", "CLOSED");
        }

        return summary;
    }
}