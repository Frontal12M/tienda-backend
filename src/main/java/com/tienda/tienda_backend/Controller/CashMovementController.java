package com.tienda.tienda_backend.Controller;

import com.tienda.tienda_backend.dto.CashMovementResponse;
import com.tienda.tienda_backend.model.CashMovement;
import com.tienda.tienda_backend.model.CashMovementType;
import com.tienda.tienda_backend.service.CashMovementService;
import com.tienda.tienda_backend.util.JSONResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cash-movements")
public class CashMovementController {

    private final CashMovementService cashMovementService;

    public CashMovementController(CashMovementService cashMovementService) {
        this.cashMovementService = cashMovementService;
    }

    private CashMovementResponse mapToCashMovementResponse(CashMovement movement) {
        return new CashMovementResponse(
                movement.getId(),
                movement.getType(),
                movement.getDescription(),
                movement.getAmount(),
                movement.getCreatedAt(),
                movement.getCashRegister() != null ? movement.getCashRegister().getId() : null,
                movement.getUser() != null ? movement.getUser().getId() : null,
                movement.getUser() != null ? movement.getUser().getName() : null,
                movement.getSale() != null ? movement.getSale().getId() : null,
                movement.getSale() != null ? movement.getSale().getFolio() : null
        );
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> createCashMovement(@RequestBody CashMovement cashMovement) {

        CashMovement savedCashMovement = cashMovementService.createCashMovement(cashMovement);

        JSONResponse response = new JSONResponse(
                "Movimiento de caja registrado correctamente",
                mapToCashMovementResponse(savedCashMovement),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> getAllCashMovements() {

        List<CashMovementResponse> cashMovements = cashMovementService.getAllCashMovements()
                .stream()
                .map(this::mapToCashMovementResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Lista de movimientos de caja",
                cashMovements,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/cash-register/{cashRegisterId}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getCashMovementsByCashRegister(@PathVariable Long cashRegisterId) {

        List<CashMovementResponse> cashMovements = cashMovementService.getCashMovementsByCashRegister(cashRegisterId)
                .stream()
                .map(this::mapToCashMovementResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Movimientos encontrados para la caja",
                cashMovements,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> getCashMovementsByType(@PathVariable CashMovementType type) {

        List<CashMovementResponse> cashMovements = cashMovementService.getCashMovementsByType(type)
                .stream()
                .map(this::mapToCashMovementResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Movimientos encontrados por tipo",
                cashMovements,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> getCashMovementsByUser(@PathVariable Long userId) {

        List<CashMovementResponse> cashMovements = cashMovementService.getCashMovementsByUser(userId)
                .stream()
                .map(this::mapToCashMovementResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Movimientos encontrados por usuario",
                cashMovements,
                true
        );

        return ResponseEntity.ok(response);
    }
}