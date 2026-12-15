package com.project.spring_e_commerce_project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.spring_e_commerce_project.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

    List<Cart> findByUserId(Long userId);

}