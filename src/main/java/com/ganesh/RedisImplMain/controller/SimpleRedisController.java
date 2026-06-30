package com.ganesh.RedisImplMain.controller;

import com.ganesh.RedisImplMain.entity.Product;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ganesh.RedisImplMain.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/simple-redis")
public class SimpleRedisController {

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    private final ProductService productService;

    SimpleRedisController(ProductService productService) {
        this.productService = productService;
    }

    // ============================
    // Save Product
    // ============================

    @PostMapping("/save-product")
    public ResponseEntity<Product> saveProduct(@Valid @RequestBody Product product) {
        logger.info("REST Request for Saving product: {}", product);
        Product savedProduct = productService.saveProduct(product);
        logger.info("REST Request for Saved product: {}", savedProduct);
        return ResponseEntity.ok(savedProduct);
    }

    // ============================
    // Get All Products
    // ============================

    @GetMapping("/get-all-products")
    public ResponseEntity<List<Product>> getAllProducts() {
        logger.info("REST Request for Retrieving all products");
        List<Product> products = productService.getAllProducts();
        logger.info("REST Request for Retrieved {} products", products.size());
        return ResponseEntity.ok(products);
    }

    // ============================
    // Get Product By ID
    // ============================

    @GetMapping("/get-product-by-id/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        logger.info("REST Request for Retrieving product with ID: {}", id);
        Product product = productService.getProductById(id);
        if (product != null) {
            logger.info("REST Request for Retrieved product: {}", product);
            return ResponseEntity.ok(product);
        } else {
            logger.info("REST Request for Product with ID: {} not found", id);
            return ResponseEntity.notFound().build();
        }
    }

    // ============================
    // Update Product
    // ============================

    @PutMapping("/update-product")
    public ResponseEntity<Product> updateProduct(@Valid @RequestBody Product product) {
        logger.info("REST Request for Updating product: {}", product);
        Product updatedProduct = productService.updateProduct(product);
        logger.info("REST Request for Updated product: {}", updatedProduct);
        return ResponseEntity.ok(updatedProduct);
    }

    // ============================
    // Delete Product By ID
    // ============================

    @DeleteMapping("/delete-product-by-id/{id}")
    public ResponseEntity<Void> deleteProductById(@PathVariable Long id) {
        logger.info("REST Request for Deleting product with ID: {}", id);
        productService.deleteProductById(id);
        logger.info("REST Request for Deleted product with ID: {}", id);
        return ResponseEntity.noContent().build();
    }

}


