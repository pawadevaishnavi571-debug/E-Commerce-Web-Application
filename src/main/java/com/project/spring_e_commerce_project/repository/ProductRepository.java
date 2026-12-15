package com.project.spring_e_commerce_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.spring_e_commerce_project.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
