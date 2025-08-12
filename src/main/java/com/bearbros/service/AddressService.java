package com.bearbros.service;

import com.bearbros.dto.AddressRequest;
import com.bearbros.model.Address;
import com.bearbros.model.User;
import com.bearbros.repository.AddressRepository;
import com.bearbros.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private UserRepository userRepository;

    public Address addAddress(String phoneNumber, AddressRequest request) {
        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Address address = new Address();
        address.setHNo(request.getHNo());
        address.setStreet(request.getStreet());
        address.setLocality(request.getLocality());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPincode(request.getPincode());
        address.setUser(user);
        return addressRepository.save(address);
    }

    public Address updateAddress(Long id, String phoneNumber, AddressRequest request) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));
        if (!address.getUser().getPhoneNumber().equals(phoneNumber)) {
            throw new RuntimeException("Unauthorized");
        }
        address.setHNo(request.getHNo());
        address.setStreet(request.getStreet());
        address.setLocality(request.getLocality());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPincode(request.getPincode());
        return addressRepository.save(address);
    }

    public void deleteAddress(Long id, String phoneNumber) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));
        if (!address.getUser().getPhoneNumber().equals(phoneNumber)) {
            throw new RuntimeException("Unauthorized");
        }
        addressRepository.deleteById(id);
    }

    public List<Address> getUserAddresses(String phoneNumber) {
        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return addressRepository.findByUser(user);
    }

    public Address getAddressById(Long id, String phoneNumber) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));
        if (!address.getUser().getPhoneNumber().equals(phoneNumber)) {
            throw new RuntimeException("Unauthorized");
        }
        return address;
    }
} 