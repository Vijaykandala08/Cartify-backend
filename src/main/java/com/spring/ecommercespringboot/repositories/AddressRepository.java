package com.spring.ecommercespringboot.repositories;

import com.spring.ecommercespringboot.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Long> {
}
