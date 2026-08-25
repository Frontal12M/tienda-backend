package com.tienda.tienda_backend.Controller;

import com.tienda.tienda_backend.dto.SaleDetailResponse;
import com.tienda.tienda_backend.dto.SaleRequest;
import com.tienda.tienda_backend.dto.SaleResponse;
import com.tienda.tienda_backend.model.Sale;
import com.tienda.tienda_backend.model.SaleDetail;
import com.tienda.tienda_backend.model.SaleStatus;
import com.tienda.tienda_backend.service.SaleService;
import com.tienda.tienda_backend.util.JSONResponse;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    private SaleDetailResponse mapToSaleDetailResponse(SaleDetail detail) {
        return new SaleDetailResponse(
                detail.getId(),
                detail.getProduct() != null ? detail.getProduct().getId() : null,
                detail.getProduct() != null ? detail.getProduct().getName() : null,
                detail.getQuantity(),
                detail.getUnitPrice(),
                detail.getSubtotal()
        );
    }

    private SaleResponse mapToSaleResponse(Sale sale) {

        List<SaleDetailResponse> details = sale.getDetails()
                .stream()
                .map(this::mapToSaleDetailResponse)
                .collect(Collectors.toList());

        return new SaleResponse(
                sale.getId(),
                sale.getFolio(),
                sale.getTotal(),
                sale.getAmountReceived(),
                sale.getChangeAmount(),
                sale.getPaymentMethod(),
                sale.getStatus(),
                sale.getCreatedAt(),
                sale.getUser() != null ? sale.getUser().getId() : null,
                sale.getUser() != null ? sale.getUser().getName() : null,
                details
        );
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> createSale(@RequestBody SaleRequest request) {

        Sale savedSale = saleService.createSale(request);

        JSONResponse response = new JSONResponse(
                "Venta registrada correctamente",
                mapToSaleResponse(savedSale),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getAllSales() {

        List<SaleResponse> sales = saleService.getAllSales()
                .stream()
                .map(this::mapToSaleResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Listado de ventas",
                sales,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getSaleById(@PathVariable Long id) {

        Sale sale = saleService.getSaleById(id);

        JSONResponse response = new JSONResponse(
                "Venta encontrada",
                mapToSaleResponse(sale),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/folio/{folio}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getSaleByFolio(@PathVariable String folio) {

        Sale sale = saleService.getSaleByFolio(folio);

        JSONResponse response = new JSONResponse(
                "Venta encontrada por folio",
                mapToSaleResponse(sale),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getSalesByStatus(@PathVariable SaleStatus status) {

        List<SaleResponse> sales = saleService.getSalesByStatus(status)
                .stream()
                .map(this::mapToSaleResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Ventas por estatus",
                sales,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getSalesByUserId(@PathVariable Long userId) {

        List<SaleResponse> sales = saleService.getSalesByUserId(userId)
                .stream()
                .map(this::mapToSaleResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Ventas por usuario",
                sales,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/date-range")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getSalesByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate
    ) {

        List<SaleResponse> sales = saleService.getSalesByDateRange(startDate, endDate)
                .stream()
                .map(this::mapToSaleResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Ventas por rango de fecha",
                sales,
                true
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/cancel")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> cancelSale(@PathVariable Long id) {

        Sale cancelledSale = saleService.cancelSale(id);

        JSONResponse response = new JSONResponse(
                "Venta cancelada correctamente",
                mapToSaleResponse(cancelledSale),
                true
        );

        return ResponseEntity.ok(response);
    }
}