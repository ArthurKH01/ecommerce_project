package com.example.demo.controller;

import com.example.demo.dto.AddressDto;
import com.example.demo.service.impl.AddressServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
@RequiredArgsConstructor
public class AddressController {
    final AddressServiceImpl addressService;

    @PostMapping("/")
    public ResponseEntity<AddressDto> createAddress(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody AddressDto addressDto
    ) {
        String email = userDetails.getUsername();
        AddressDto createdAddress = addressService.createAddress(email, addressDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAddress);
    }

    @GetMapping
    public ResponseEntity<AddressDto> getAddress(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        String email = userDetails.getUsername();
        AddressDto addressDto = addressService.getAddressByUserEmail(email);
        return ResponseEntity.ok().body(addressDto);
    }

    @PutMapping
    public ResponseEntity<AddressDto> updateAddress(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody AddressDto addressDto
    ) {
        String email = userDetails.getUsername();
        AddressDto updatedAddress = addressService.updateAddress(email, addressDto);
        return ResponseEntity.ok().body(updatedAddress);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAddress(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        String email = userDetails.getUsername();
        addressService.deleteAddress(email);
        return ResponseEntity.noContent().build();
    }
}
