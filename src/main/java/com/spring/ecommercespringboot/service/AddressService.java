package com.spring.ecommercespringboot.service;

import com.spring.ecommercespringboot.model.User;
import com.spring.ecommercespringboot.payload.AddressDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface AddressService {
    AddressDTO createAddress(AddressDTO addressDTO, User user);

    List<AddressDTO> getAddress();

    AddressDTO getAddressesById(Long addressId);

    List<AddressDTO> getUserAddresses(User user);

    AddressDTO updateAddress(Long addressId,AddressDTO addressDTO);

    String deleteAddressById(Long addressId);
}
