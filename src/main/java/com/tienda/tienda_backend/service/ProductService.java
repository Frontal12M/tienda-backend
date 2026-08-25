package com.tienda.tienda_backend.service;

import com.tienda.tienda_backend.model.Product;

import java.util.List;

public interface ProductService {

    Product createProduct(Product product);

    List<Product> getAllProducts();

    List<Product> getActiveProducts();

    Product getProductById(Long id);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);

    Product activateProduct(Long id);

    Product deactivateProduct(Long id);

    List<Product> getProductsByCategoryId(Long categoryId);

    Product getProductByBarcode(String barcode);

    List<Product> getLowStockProducts();
    Product changeProductStatus(Long id);
}