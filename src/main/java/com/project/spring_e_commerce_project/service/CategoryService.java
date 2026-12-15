package com.project.spring_e_commerce_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.spring_e_commerce_project.entity.Category;
import com.project.spring_e_commerce_project.exception.ResourceNotFoundException;
import com.project.spring_e_commerce_project.repository.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository repo;

    // CREATE
    public Category addCategory(Category category) {
        return repo.save(category);
    }

    // GET ALL
    public List<Category> getAllCategories() {
        return repo.findAll();
    }

    // GET BY ID
    public Category getCategoryById(Long id) {

        return repo.findById(id).orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id: " + id));
    }

    // UPDATE
    public Category updateCategory(Long id, Category category) {

        Category existing = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id: " + id));

        existing.setName(category.getName());

        return repo.save(existing);
    }

    // DELETE
    public String deleteCategory(Long id) {

        Category existing = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id: " + id));

        repo.delete(existing);

        return "Category deleted successfully";
    }
}