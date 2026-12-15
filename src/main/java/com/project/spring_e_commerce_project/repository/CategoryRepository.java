package com.project.spring_e_commerce_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.spring_e_commerce_project.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}