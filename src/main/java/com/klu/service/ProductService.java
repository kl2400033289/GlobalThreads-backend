package com.klu.service;

import com.klu.entity.Product;
import com.klu.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    // ✅ Constructor (you were missing this properly)
    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    // ✅ Get all products
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // ✅ Sync products (replace all)
    public void syncProducts(List<Product> products) {
        repo.deleteAll();
        repo.saveAll(products);
    }

    // ✅ Delete product
    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }

    // ✅ Get product by ID
    public Product getProductById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // ✅ Create product
    public Product createProduct(Product product) {
        return repo.save(product);
    }

    // ✅ Update product
    public Product updateProduct(Long id, Product updatedProduct) {

        Product product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setTitle(updatedProduct.getTitle());
        product.setPrice(updatedProduct.getPrice());
        product.setCategory(updatedProduct.getCategory());
        product.setRating(updatedProduct.getRating());
        product.setDescription(updatedProduct.getDescription());

        product.setGender(updatedProduct.getGender());
        product.setSizes(updatedProduct.getSizes());
        product.setProductStory(updatedProduct.getProductStory());
        product.setReviewsCount(updatedProduct.getReviewsCount());

        return repo.save(product);
    }
}