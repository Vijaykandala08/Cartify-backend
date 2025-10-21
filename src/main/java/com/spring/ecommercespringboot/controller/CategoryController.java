package com.spring.ecommercespringboot.controller;

import com.spring.ecommercespringboot.config.AppConstants;
import com.spring.ecommercespringboot.model.Category;
import com.spring.ecommercespringboot.payload.CategoryRequestDTO;
import com.spring.ecommercespringboot.payload.CategoryResponseDTO;
import com.spring.ecommercespringboot.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {
    private CategoryService categoryService;
    @Autowired
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
//    @GetMapping("/public/categories")
    @RequestMapping(value="/public/categories",method= RequestMethod.GET)
    public ResponseEntity<CategoryResponseDTO> getAllCategories(
            @RequestParam(name = "pageNumber",defaultValue = AppConstants.PAGE_NUMBER,required = false) Integer pageNumber,
            @RequestParam(name = "pageSize",defaultValue = AppConstants.PAGE_SIZE,required = false) Integer pageSize,
            @RequestParam(name="sortBy",defaultValue = AppConstants.SORT_CATEGORIES_BY,required = false) String sortBy,
            @RequestParam(name="sortOrder",defaultValue = AppConstants.SORT_DIRECTION,required = false) String sortOrder)
    {
        CategoryResponseDTO categoryResponseDTO = categoryService.getCategories(pageNumber, pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(categoryResponseDTO,HttpStatus.OK);
    }

//    @PostMapping("/public/categories")
    @RequestMapping(value="/admin/categories",method= RequestMethod.POST)
    public ResponseEntity<CategoryRequestDTO> createCategory(@Valid @RequestBody CategoryRequestDTO categoryRequestDTO) {
        CategoryRequestDTO savedCategoryDTO = categoryService.createCategory(categoryRequestDTO);
        return new ResponseEntity<>(savedCategoryDTO,HttpStatus.CREATED);
    }

    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<CategoryRequestDTO> deleteCategory(@PathVariable Long categoryId) {
        CategoryRequestDTO deletedCategory = categoryService.deleteCategory(categoryId);
        return new ResponseEntity<>(deletedCategory, HttpStatus.OK);


    }
    @PutMapping("/admin/categories/{categoryId}")
    public ResponseEntity<CategoryRequestDTO> updateCategory(@Valid @RequestBody CategoryRequestDTO categoryRequestDTO,@PathVariable Long categoryId){
            CategoryRequestDTO savedCategoryDTO = categoryService.updateCategory(categoryRequestDTO,categoryId);
            return new ResponseEntity<>(savedCategoryDTO, HttpStatus.OK);
    }


}
