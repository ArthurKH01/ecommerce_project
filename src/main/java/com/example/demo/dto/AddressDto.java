package com.example.demo.dto;

public record AddressDto(
        String region,
        String state,
        String city,
        String street,
        String companyName,
        String homeType,
        String postalCode,
        String phone
) {
}
