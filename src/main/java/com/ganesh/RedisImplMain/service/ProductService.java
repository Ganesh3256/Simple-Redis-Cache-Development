package com.ganesh.RedisImplMain.service;

import com.ganesh.RedisImplMain.entity.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.ganesh.RedisImplMain.repository.SimpleRedisRepository;

import java.util.List;

@Service
public class ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    private final SimpleRedisRepository simpleRedisRepository;

    public ProductService(SimpleRedisRepository simpleRedisRepository) {
        this.simpleRedisRepository = simpleRedisRepository;
    }

    /**
     * Saves a product.
     *
     * @param product the product to save
     * @return the saved product
     */
    public Product saveProduct(Product product) {
        logger.info("SERVICE | Saving product: {}", product);
        Product product1 = simpleRedisRepository.save(product);
        logger.info(" SERVICE | Product saved: {}", product1);
        return product1;
    }

    /**
     * Get All Products.
     *
     */
    public List<Product> getAllProducts() {
        logger.info("SERVICE |Retrieving all products");
        List<Product> products = simpleRedisRepository.findAll();
        logger.info("SERVICE |Retrieved {} products", products.size());
        return products;
    }

    /**
     * Retrieves a product by its ID.
     *
     * @param id the ID of the product
     * @return the product if found, otherwise null
     */
    @Cacheable(value = "products", key = "#id")
    public Product getProductById(Long id) {
        logger.info("SERVICE |Retrieving product with ID: {}", id);
        return simpleRedisRepository.findById(id).orElse(null);

    }

    /**
     * Updates a product.
     *
     * @param product the product to update
     * @return the updated product
     */
    @CachePut(value="products",key="#product.id")
    public Product updateProduct(Product product) {
        logger.info("SERVICE |Updating product: {}", product);
        Product updatedProduct = simpleRedisRepository.save(product);
        logger.info("SERVICE |Product updated: {}", updatedProduct);
        return updatedProduct;
    }

    /**
     * Deletes a product by its ID.
     *
     * @param id the ID of the product to delete
     */
    @CacheEvict(value = "products", key = "#id")
    public void deleteProductById(Long id) {
        logger.info("SERVICE |Deleting product with ID: {}", id);
        simpleRedisRepository.deleteById(id);
        logger.info("SERVICE | Product with ID {} deleted", id);
    }

}
