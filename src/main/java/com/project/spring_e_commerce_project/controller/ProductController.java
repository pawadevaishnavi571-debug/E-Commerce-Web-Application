package com.project.spring_e_commerce_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.spring_e_commerce_project.entity.Product;
import com.project.spring_e_commerce_project.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    // ADD PRODUCT
    @PostMapping
    public Product add(@RequestBody Product product) {
        return service.addProduct(product);
    }

    // GET ALL PRODUCTS
    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    // GET PRODUCT BY ID
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    // UPDATE PRODUCT
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    // DELETE PRODUCT
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.deleteProduct(id);
    }
}


//{------------>insert
//	  "name": "Laptop",
//	  "price": 55000,
//	  "quantity": 5,
//	  "category": {
//	    "id": 1
//	  }
//	}