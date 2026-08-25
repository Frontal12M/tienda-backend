package com.tienda.tienda_backend.ServiceImpl;

import com.tienda.tienda_backend.dto.InventoryMovementRequest;
import com.tienda.tienda_backend.model.InventoryMovement;
import com.tienda.tienda_backend.model.InventoryMovementType;
import com.tienda.tienda_backend.model.Product;
import com.tienda.tienda_backend.model.User;
import com.tienda.tienda_backend.repository.InventoryMovementRepository;
import com.tienda.tienda_backend.repository.ProductRepository;
import com.tienda.tienda_backend.repository.UserRepository;
import com.tienda.tienda_backend.service.InventoryMovementService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryMovementServiceImpl implements InventoryMovementService {

    private final InventoryMovementRepository inventoryMovementRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public InventoryMovementServiceImpl(
            InventoryMovementRepository inventoryMovementRepository,
            ProductRepository productRepository,
            UserRepository userRepository
    ) {
        this.inventoryMovementRepository = inventoryMovementRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<InventoryMovement> getAllInventoryMovements() {
        return inventoryMovementRepository.findAll();
    }

    @Override
    public InventoryMovement getInventoryMovementById(Long id) {
        return inventoryMovementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movimiento de inventario no encontrado"));
    }

    @Override
    public List<InventoryMovement> getInventoryMovementsByProductId(Long productId) {
        return inventoryMovementRepository.findByProductId(productId);
    }

    @Override
    public List<InventoryMovement> getInventoryMovementsByType(InventoryMovementType type) {
        return inventoryMovementRepository.findByType(type);
    }

    @Override
    public List<InventoryMovement> getInventoryMovementsByUserId(Long userId) {
        return inventoryMovementRepository.findByUserId(userId);
    }

    @Override
    public List<InventoryMovement> getInventoryMovementsBySaleId(Long saleId) {
        return inventoryMovementRepository.findBySaleId(saleId);
    }

    @Override
    public InventoryMovement createInventoryMovement(InventoryMovementRequest request) {

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + request.getProductId()));

        User user = null;

        if (request.getUserId() != null) {
            user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + request.getUserId()));
        }

        Integer previousStock = product.getStock();
        Integer newStock = previousStock;

        if (request.getType() == InventoryMovementType.PURCHASE) {

            // Entrada por compra
            newStock = previousStock + request.getQuantity();

        } else if (request.getType() == InventoryMovementType.SALE) {

            // Salida por venta o salida manual
            if (previousStock < request.getQuantity()) {
                throw new RuntimeException("Stock insuficiente para realizar la salida");
            }

            newStock = previousStock - request.getQuantity();

        } else if (request.getType() == InventoryMovementType.RETURN) {

            // Entrada por devolución
            newStock = previousStock + request.getQuantity();

        } else if (request.getType() == InventoryMovementType.ADJUSTMENT) {

            // Ajuste: la cantidad será el nuevo stock final
            newStock = request.getQuantity();

        } else {
            throw new RuntimeException("Tipo de movimiento de inventario no válido");
        }

        product.setStock(newStock);
        productRepository.save(product);

        InventoryMovement movement = new InventoryMovement();
        movement.setProduct(product);
        movement.setUser(user);
        movement.setType(request.getType());
        movement.setQuantity(request.getQuantity());
        movement.setPreviousStock(previousStock);
        movement.setNewStock(newStock);
        movement.setReason(request.getReason());

        return inventoryMovementRepository.save(movement);
    }
}