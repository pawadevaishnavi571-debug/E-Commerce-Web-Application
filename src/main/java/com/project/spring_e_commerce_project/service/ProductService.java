package com.project.spring_e_commerce_project.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.project.spring_e_commerce_project.entity.Product;
import com.project.spring_e_commerce_project.repository.ProductRepository;



@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public Product addProduct(Product product) {
        return repo.save(product);
    }

    // GET ALL
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // GET BY ID
    public Product getProductById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // UPDATE
    public Product updateProduct(Long id, Product product) {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        existing.setCategory(product.getCategory());

        return repo.save(existing);
    }

    // DELETE
    public String deleteProduct(Long id) {
        repo.deleteById(id);
        return "Product deleted";
    }
 
}