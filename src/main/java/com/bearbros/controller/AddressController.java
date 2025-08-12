package com.bearbros.controller;

import com.bearbros.dto.AddressRequest;
import com.bearbros.model.Address;
import com.bearbros.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/address")
@CrossOrigin(origins = "http://localhost:3000")
public class AddressController {
    @Autowired
    private AddressService addressService;

    @PostMapping
    public ResponseEntity<Address> addAddress(Authentication authentication, @RequestBody AddressRequest request) {
        String phoneNumber = authentication.getName();
        Address address = addressService.addAddress(phoneNumber, request);
        return ResponseEntity.ok(address);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Address> updateAddress(Authentication authentication, @PathVariable Long id, @RequestBody AddressRequest request) {
        String phoneNumber = authentication.getName();
        Address address = addressService.updateAddress(id, phoneNumber, request);
        return ResponseEntity.ok(address);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAddress(Authentication authentication, @PathVariable Long id) {
        String phoneNumber = authentication.getName();
        addressService.deleteAddress(id, phoneNumber);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<Address>> getUserAddresses(Authentication authentication) {
        String phoneNumber = authentication.getName();
        List<Address> addresses = addressService.getUserAddresses(phoneNumber);
        return ResponseEntity.ok(addresses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Address> getAddressById(Authentication authentication, @PathVariable Long id) {
        String phoneNumber = authentication.getName();
        Address address = addressService.getAddressById(id, phoneNumber);
        return ResponseEntity.ok(address);
    }
} 