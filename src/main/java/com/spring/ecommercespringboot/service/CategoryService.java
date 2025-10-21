package com.spring.ecommercespringboot.service;
import com.spring.ecommercespringboot.model.Category;
import com.spring.ecommercespringboot.payload.CategoryRequestDTO;
import com.spring.ecommercespringboot.payload.CategoryResponseDTO;
import org.springframework.context.aot.ApplicationContextAotGenerator;

import java.util.List;

public interface CategoryService {
    CategoryResponseDTO getCategories(Integer pageNumber, Integer pageSize,String sortBy,String sortOrder);
    CategoryRequestDTO createCategory(CategoryRequestDTO categoryRequestDTO);

    CategoryRequestDTO deleteCategory(Long categoryId);

    CategoryRequestDTO updateCategory(CategoryRequestDTO categoryRequestDTO, Long categoryId);

}

