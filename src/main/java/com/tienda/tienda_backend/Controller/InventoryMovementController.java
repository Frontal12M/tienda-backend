package com.tienda.tienda_backend.Controller;

import com.tienda.tienda_backend.dto.InventoryMovementRequest;
import com.tienda.tienda_backend.dto.InventoryMovementResponse;
import com.tienda.tienda_backend.model.InventoryMovement;
import com.tienda.tienda_backend.model.InventoryMovementType;
import com.tienda.tienda_backend.service.InventoryMovementService;
import com.tienda.tienda_backend.util.JSONResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory-movements")
@PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
public class InventoryMovementController {

    private final InventoryMovementService inventoryMovementService;

    public InventoryMovementController(InventoryMovementService inventoryMovementService) {
        this.inventoryMovementService = inventoryMovementService;
    }

    @PostMapping
    public ResponseEntity<JSONResponse> createInventoryMovement(
            @Valid @RequestBody InventoryMovementRequest request
    ) {

        InventoryMovement movement = inventoryMovementService.createInventoryMovement(request);

        InventoryMovementResponse movementResponse = mapToResponse(movement);

        JSONResponse response = new JSONResponse(
                "Movimiento de inventario registrado correctamente",
                movementResponse,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<JSONResponse> getAllInventoryMovements() {

        List<InventoryMovement> movements = inventoryMovementService.getAllInventoryMovements();

        List<InventoryMovementResponse> movementResponses = movements.stream()
                .map(this::mapToResponse)
                .toList();

        JSONResponse response = new JSONResponse(
                "Movimientos de inventario obtenidos correctamente",
                movementResponses,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JSONResponse> getInventoryMovementById(@PathVariable Long id) {

        InventoryMovement movement = inventoryMovementService.getInventoryMovementById(id);

        InventoryMovementResponse movementResponse = mapToResponse(movement);

        JSONResponse response = new JSONResponse(
                "Movimiento de inventario encontrado",
                movementResponse,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<JSONResponse> getInventoryMovementsByProductId(@PathVariable Long productId) {

        List<InventoryMovement> movements = inventoryMovementService.getInventoryMovementsByProductId(productId);

        List<InventoryMovementResponse> movementResponses = movements.stream()
                .map(this::mapToResponse)
                .toList();

        JSONResponse response = new JSONResponse(
                "Movimientos de inventario por producto",
                movementResponses,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<JSONResponse> getInventoryMovementsByType(@PathVariable InventoryMovementType type) {

        List<InventoryMovement> movements = inventoryMovementService.getInventoryMovementsByType(type);

        List<InventoryMovementResponse> movementResponses = movements.stream()
                .map(this::mapToResponse)
                .toList();

        JSONResponse response = new JSONResponse(
                "Movimientos de inventario por tipo",
                movementResponses,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<JSONResponse> getInventoryMovementsByUserId(@PathVariable Long userId) {

        List<InventoryMovement> movements = inventoryMovementService.getInventoryMovementsByUserId(userId);

        List<InventoryMovementResponse> movementResponses = movements.stream()
                .map(this::mapToResponse)
                .toList();

        JSONResponse response = new JSONResponse(
                "Movimientos de inventario por usuario",
                movementResponses,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/sale/{saleId}")
    public ResponseEntity<JSONResponse> getInventoryMovementsBySaleId(@PathVariable Long saleId) {

        List<InventoryMovement> movements = inventoryMovementService.getInventoryMovementsBySaleId(saleId);

        List<InventoryMovementResponse> movementResponses = movements.stream()
                .map(this::mapToResponse)
                .toList();

        JSONResponse response = new JSONResponse(
                "Movimientos de inventario por venta",
                movementResponses,
                true
        );

        return ResponseEntity.ok(response);
    }

    private InventoryMovementResponse mapToResponse(InventoryMovement movement) {

        return new InventoryMovementResponse(
                movement.getId(),
                movement.getType(),
                movement.getQuantity(),
                movement.getPreviousStock(),
                movement.getNewStock(),
                movement.getReason(),
                movement.getCreatedAt(),

                movement.getProduct() != null ? movement.getProduct().getId() : null,
                movement.getProduct() != null ? movement.getProduct().getName() : null,

                movement.getUser() != null ? movement.getUser().getId() : null,
                movement.getUser() != null ? movement.getUser().getName() : null,

                movement.getSale() != null ? movement.getSale().getId() : null,
                movement.getSale() != null ? "VENTA-" + movement.getSale().getId() : null
        );
    }
}