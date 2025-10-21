package com.spring.ecommercespringboot.repositories;

import com.spring.ecommercespringboot.model.AppRole;
import com.spring.ecommercespringboot.model.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long>{
    

    Boolean existsByEmail(String email);


    boolean existsByUserName(@NotBlank @Size(min = 3, max = 20) String username);

    Optional<User> findByUserName(String username);

    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.roleName= :role")
    Page<User> findByRoleName(@Param("role") AppRole appRole, Pageable pageable);
}
