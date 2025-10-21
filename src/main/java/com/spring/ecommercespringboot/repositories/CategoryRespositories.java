package com.spring.ecommercespringboot.repositories;

import com.spring.ecommercespringboot.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRespositories extends JpaRepository<Category, Long> {


    Category findByCategoryName(@NotBlank(message = "Name can't be blank") @Size(min = 5,message = "Category name must contain atleast 5 characters") String categoryName);

}
