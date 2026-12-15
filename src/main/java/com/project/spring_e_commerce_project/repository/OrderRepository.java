package com.project.spring_e_commerce_project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.spring_e_commerce_project.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{
	 List<Order> findByUserId(Long userId);
}
