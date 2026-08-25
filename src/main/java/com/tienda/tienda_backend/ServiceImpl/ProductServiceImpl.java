package com.tienda.tienda_backend.ServiceImpl;

import com.tienda.tienda_backend.model.Category;
import com.tienda.tienda_backend.model.Product;
import com.tienda.tienda_backend.repository.CategoryRepository;
import com.tienda.tienda_backend.repository.ProductRepository;
import com.tienda.tienda_backend.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository,
                              CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product createProduct(Product product) {

        if (product.getBarcode() != null && !product.getBarcode().isBlank()
                && productRepository.existsByBarcode(product.getBarcode())) {
            throw new RuntimeException("Ya existe un producto con ese código de barras");
        }

        if (product.getCategory() == null || product.getCategory().getId() == null) {
            throw new RuntimeException("Debe seleccionar una categoría para el producto");
        }

        Category category = categoryRepository.findById(product.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("La categoría seleccionada no existe"));

        product.setCategory(category);

        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    @Override
    public Product changeProductStatus(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));

        product.setActive(!product.getActive());

        return productRepository.save(product);
    }

    @Override
    public List<Product> getActiveProducts() {
        return productRepository.findByActiveTrue();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public Product updateProduct(Long id, Product productData) {

        Product product = getProductById(id);

        if (productData.getBarcode() != null && !productData.getBarcode().isBlank()
                && !productData.getBarcode().equals(product.getBarcode())
                && productRepository.existsByBarcode(productData.getBarcode())) {
            throw new RuntimeException("Ya existe un producto con ese código de barras");
        }

        if (productData.getCategory() == null || productData.getCategory().getId() == null) {
            throw new RuntimeException("Debe seleccionar una categoría para el producto");
        }

        Category category = categoryRepository.findById(productData.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("La categoría seleccionada no existe"));

        product.setName(productData.getName());
        product.setDescription(productData.getDescription());
        product.setBarcode(productData.getBarcode());
        product.setPurchasePrice(productData.getPurchasePrice());
        product.setSalePrice(productData.getSalePrice());
        product.setStock(productData.getStock());
        product.setMinimumStock(productData.getMinimumStock());
        product.setCategory(category);

        if (productData.getActive() != null) {
            product.setActive(productData.getActive());
        }

        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }

    @Override
    public Product activateProduct(Long id) {
        Product product = getProductById(id);
        product.setActive(true);
        return productRepository.save(product);
    }

    @Override
    public Product deactivateProduct(Long id) {
        Product product = getProductById(id);
        product.setActive(false);
        return productRepository.save(product);
    }

    @Override
    public List<Product> getProductsByCategoryId(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    @Override
    public Product getProductByBarcode(String barcode) {
        return productRepository.findByBarcode(barcode)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ese código de barras"));
    }

    @Override
    public List<Product> getLowStockProducts() {
        return productRepository.findLowStockProducts();
    }
}