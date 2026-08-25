package com.tienda.tienda_backend.Controller;

import com.tienda.tienda_backend.dto.CashRegisterResponse;
import com.tienda.tienda_backend.dto.CloseCashRegisterRequest;
import com.tienda.tienda_backend.dto.OpenCashRegisterRequest;
import com.tienda.tienda_backend.model.CashRegister;
import com.tienda.tienda_backend.service.CashRegisterService;
import com.tienda.tienda_backend.util.JSONResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cash-registers")
public class CashRegisterController {

    private final CashRegisterService cashRegisterService;

    public CashRegisterController(CashRegisterService cashRegisterService) {
        this.cashRegisterService = cashRegisterService;
    }

    private CashRegisterResponse mapToCashRegisterResponse(CashRegister cashRegister) {
        return new CashRegisterResponse(
                cashRegister.getId(),
                cashRegister.getOpeningAmount(),
                cashRegister.getExpectedAmount(),
                cashRegister.getClosingAmount(),
                cashRegister.getDifference(),
                cashRegister.getStatus(),
                cashRegister.getOpenedAt(),
                cashRegister.getClosedAt(),
                cashRegister.getOpenedBy() != null ? cashRegister.getOpenedBy().getId() : null,
                cashRegister.getOpenedBy() != null ? cashRegister.getOpenedBy().getName() : null,
                cashRegister.getClosedBy() != null ? cashRegister.getClosedBy().getId() : null,
                cashRegister.getClosedBy() != null ? cashRegister.getClosedBy().getName() : null
        );
    }

    @PostMapping("/open")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> openCashRegister(@RequestBody OpenCashRegisterRequest request) {

        CashRegister cashRegister = cashRegisterService.openCashRegister(request);

        JSONResponse response = new JSONResponse(
                "Caja abierta correctamente",
                mapToCashRegisterResponse(cashRegister),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> getAllCashRegisters() {

        List<CashRegisterResponse> cashRegisters = cashRegisterService.getAllCashRegisters()
                .stream()
                .map(this::mapToCashRegisterResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Listado de cajas",
                cashRegisters,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/open")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getOpenCashRegister() {

        try {
            CashRegister cashRegister = cashRegisterService.getOpenCashRegister();

            JSONResponse response = new JSONResponse(
                    "Caja abierta encontrada",
                    mapToCashRegisterResponse(cashRegister),
                    true
            );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            JSONResponse response = new JSONResponse(
                    "No hay caja abierta",
                    null,
                    false
            );

            return ResponseEntity.ok(response);
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getCashRegisterById(@PathVariable Long id) {

        CashRegister cashRegister = cashRegisterService.getCashRegisterById(id);

        JSONResponse response = new JSONResponse(
                "Caja encontrada",
                mapToCashRegisterResponse(cashRegister),
                true
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/close")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> closeCashRegister(
            @PathVariable Long id,
            @RequestBody CloseCashRegisterRequest request
    ) {

        CashRegister cashRegister = cashRegisterService.closeCashRegister(id, request);

        JSONResponse response = new JSONResponse(
                "Caja cerrada correctamente",
                mapToCashRegisterResponse(cashRegister),
                true
        );

        return ResponseEntity.ok(response);
    }
}