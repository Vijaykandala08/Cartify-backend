package com.spring.ecommercespringboot.service;
import com.spring.ecommercespringboot.exceptions.APIException;
import com.spring.ecommercespringboot.exceptions.ResourceNotFoundException;
import com.spring.ecommercespringboot.model.Category;
import com.spring.ecommercespringboot.payload.CategoryRequestDTO;
import com.spring.ecommercespringboot.payload.CategoryResponseDTO;
import com.spring.ecommercespringboot.repositories.CategoryRespositories;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
public class CategoryServiceImpl implements CategoryService {
//    private List<Category> categories = new ArrayList<>();
//    private long nextId = 1L;

    @Autowired // Injecting an instance of a class that implements the JPA repository
    private CategoryRespositories categoryRespositories;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    public CategoryResponseDTO getCategories(Integer pageNumber, Integer pageSize,String sortBy,String sortOrder) {
        Sort sortByandOrder = sortOrder.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable  pageDetails = PageRequest.of(pageNumber, pageSize, sortByandOrder);
        Page<Category> categoryPage = categoryRespositories.findAll(pageDetails);
        List<Category> categories = categoryPage.getContent();
        if(categories.isEmpty())
            throw new APIException("No category created till now");
        List<CategoryRequestDTO> categoryDTOS = categories.stream()
                .map(category -> modelMapper.map(category, CategoryRequestDTO.class))
                .toList();

        CategoryResponseDTO categoryResponseDTO = new CategoryResponseDTO();
        categoryResponseDTO.setContent(categoryDTOS);
        categoryResponseDTO.setPageNumber(categoryPage.getNumber());
        categoryResponseDTO.setPageSize(categoryPage.getSize());
        categoryResponseDTO.setTotalElements((int) categoryPage.getTotalElements());
        categoryResponseDTO.setTotalPages((int) categoryPage.getTotalPages());
        categoryResponseDTO.setLastPage(categoryPage.isLast());


        return categoryResponseDTO;

    }


    @Override
    public CategoryRequestDTO createCategory(CategoryRequestDTO categoryRequestDTO) {
        Category category = modelMapper.map(categoryRequestDTO, Category.class);
        Category savedCategoryFromDB  = categoryRespositories.findByCategoryName(category.getCategoryName());
        if (savedCategoryFromDB != null)
            throw new APIException("Category With these name " +  category.getCategoryName() + " already exists");
//        category.setCategoryId(nextId++);
        Category savedCategory = categoryRespositories.save(category);
        return modelMapper.map(savedCategory, CategoryRequestDTO.class);
//        CategoryRequestDTO savedCategoryDTO = modelMapper.map(savedCategory, CategoryRequestDTO.class);
//        return savedCategoryDTO;


    }
    @Override
    public CategoryRequestDTO deleteCategory(Long categoryId) {
        Category category = categoryRespositories.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category","categoryId",categoryId));

        categoryRespositories.delete(category);
        return modelMapper.map(category, CategoryRequestDTO.class);
    }

    @Override
    public CategoryRequestDTO updateCategory(CategoryRequestDTO categoryRequestDTO,Long categoryId) {
        Category savedCategory = categoryRespositories.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category","categoryId",categoryId));
        Category category = modelMapper.map(categoryRequestDTO, Category.class);
        category.setCategoryId(categoryId);
        savedCategory =  categoryRespositories.save(category);
        return modelMapper.map(savedCategory, CategoryRequestDTO.class);




    }


}
