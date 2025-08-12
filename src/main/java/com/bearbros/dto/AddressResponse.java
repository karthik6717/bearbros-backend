package com.bearbros.dto;

import lombok.Data;

@Data
public class AddressResponse {
    private Long id;
    private String hNo;
    private String street;
    private String locality;
    private String city;
    private String state;
    private String pincode;
} 