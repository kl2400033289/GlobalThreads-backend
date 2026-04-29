package com.klu.controller;

import com.klu.entity.Product;
import com.klu.model.ProductSyncRequest;
import com.klu.service.ProductService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") 
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // ✅ Health check
    @GetMapping("/health")
    public String health() {
        return "Backend is running!";
    }

    // ✅ GET ALL PRODUCTS
    @GetMapping("/products")
    public List<Product> getProducts() {
        return service.getAllProducts();
    }

    // ✅ GET PRODUCT BY ID
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    // ✅ CREATE PRODUCT
    @PostMapping("/products")
    public Product createProduct(@RequestBody Product product) {
        return service.createProduct(product);
    }

    // ✅ UPDATE PRODUCT
    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    // ✅ DELETE PRODUCT
    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Product deleted";
    }

    // ✅ SYNC PRODUCTS (keep your existing one)
    @PutMapping("/products/sync")
    public String syncProducts(@RequestBody ProductSyncRequest request) {
        service.syncProducts(request.getProducts());
        return "Products synced successfully";
    }
}