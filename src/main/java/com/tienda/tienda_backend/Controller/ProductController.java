package com.tienda.tienda_backend.Controller;

import com.tienda.tienda_backend.dto.ProductResponse;
import com.tienda.tienda_backend.model.Product;
import com.tienda.tienda_backend.service.ProductService;
import com.tienda.tienda_backend.util.JSONResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    private ProductResponse mapToProductResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getBarcode(),
                product.getPurchasePrice(),
                product.getSalePrice(),
                product.getStock(),
                product.getMinimumStock(),
                product.getActive(),
                product.getCreatedAt(),
                product.getCategory() != null ? product.getCategory().getId() : null,
                product.getCategory() != null ? product.getCategory().getName() : null
        );
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> createProduct(@Valid @RequestBody Product product) {

        Product savedProduct = productService.createProduct(product);

        JSONResponse response = new JSONResponse(
                "Producto registrado correctamente",
                mapToProductResponse(savedProduct),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getAllProducts() {

        List<ProductResponse> products = productService.getAllProducts()
                .stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Listado de productos",
                products,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getActiveProducts() {

        List<ProductResponse> products = productService.getActiveProducts()
                .stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Listado de productos activos",
                products,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/low-stock")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> getLowStockProducts() {

        List<ProductResponse> products = productService.getLowStockProducts()
                .stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Listado de productos con bajo stock",
                products,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getProductById(@PathVariable Long id) {

        Product product = productService.getProductById(id);

        JSONResponse response = new JSONResponse(
                "Producto encontrado",
                mapToProductResponse(product),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/category/{categoryId}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getProductsByCategoryId(@PathVariable Long categoryId) {

        List<ProductResponse> products = productService.getProductsByCategoryId(categoryId)
                .stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Productos por categoría",
                products,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/barcode/{barcode}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getProductByBarcode(@PathVariable String barcode) {

        Product product = productService.getProductByBarcode(barcode);

        JSONResponse response = new JSONResponse(
                "Producto encontrado por código de barras",
                mapToProductResponse(product),
                true
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody Product product) {

        Product updatedProduct = productService.updateProduct(id, product);

        JSONResponse response = new JSONResponse(
                "Producto actualizado correctamente",
                mapToProductResponse(updatedProduct),
                true
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/activate")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> activateProduct(@PathVariable Long id) {

        Product product = productService.activateProduct(id);

        JSONResponse response = new JSONResponse(
                "Producto activado correctamente",
                mapToProductResponse(product),
                true
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/deactivate")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> deactivateProduct(@PathVariable Long id) {

        Product product = productService.deactivateProduct(id);

        JSONResponse response = new JSONResponse(
                "Producto desactivado correctamente",
                mapToProductResponse(product),
                true
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        JSONResponse response = new JSONResponse(
                "Producto eliminado correctamente",
                null,
                true
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> changeProductStatus(@PathVariable Long id) {

        Product updatedProduct = productService.changeProductStatus(id);

        JSONResponse response = new JSONResponse(
                "Estado del producto actualizado correctamente",
                mapToProductResponse(updatedProduct),
                true
        );

        return ResponseEntity.ok(response);
    }
}