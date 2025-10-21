package com.spring.ecommercespringboot.controller;

import com.spring.ecommercespringboot.model.User;
import com.spring.ecommercespringboot.payload.AddressDTO;
import com.spring.ecommercespringboot.service.AddressService;
import com.spring.ecommercespringboot.utils.AuthUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AddressController {

    @Autowired
    AuthUtil authUtil;

    @Autowired
    AddressService addressService;


    @PostMapping("/addresses")
    public ResponseEntity<AddressDTO> createAddress(@Valid @RequestBody AddressDTO addressDTO){
        User user = authUtil.LoggedInUser();
        AddressDTO savedAddressDTO = addressService.createAddress(addressDTO,user);
        return new  ResponseEntity<>(savedAddressDTO,HttpStatus.CREATED);

    }
    @GetMapping("/addresses")
    public ResponseEntity<List<AddressDTO>> getAddresses(){
        List<AddressDTO> addressDTOList = addressService.getAddress();
        return new ResponseEntity<>(addressDTOList,HttpStatus.OK);

    }

    @GetMapping("/addresses/{addressId}")
    public ResponseEntity<AddressDTO> getAddressById(@PathVariable Long addressId){
        AddressDTO addressDTO = addressService.getAddressesById(addressId);
        return new ResponseEntity<>(addressDTO,HttpStatus.OK);
    }

    @GetMapping("/users/addresses")
    public ResponseEntity<List<AddressDTO>> getAddressesByUserId(){
        User user = authUtil.LoggedInUser();
        List<AddressDTO> addressDTOList = addressService.getUserAddresses(user);
        return new ResponseEntity<>(addressDTOList,HttpStatus.OK);
    }

    @PutMapping("/addresses/{addressId}")
    public ResponseEntity<AddressDTO> updateAddressById(@PathVariable Long addressId,@Valid @RequestBody AddressDTO addressDTO){
        AddressDTO updateAddress =  addressService.updateAddress(addressId,addressDTO);
        return new ResponseEntity<>(updateAddress,HttpStatus.OK);
    }

    @DeleteMapping("/addresses/{addressId}")
    public ResponseEntity<String> deleteAddress(@PathVariable Long addressId){
        String status = addressService.deleteAddressById(addressId);
        return new  ResponseEntity<>(status,HttpStatus.OK);
    }

}
