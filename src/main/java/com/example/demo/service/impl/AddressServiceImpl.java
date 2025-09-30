package com.example.demo.service.impl;

import com.example.demo.dto.AddressDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mappers.AddressMapper;
import com.example.demo.model.Address;
import com.example.demo.model.User;
import com.example.demo.repository.AddressRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl {
    final UserRepository userRepository;
    final AddressRepository addressRepository;
    final AddressMapper addressMapper;

    @Transactional
    public AddressDto createAddress(String email, AddressDto addressDto) {
        User user = getUserByEmail(email);
        Address address = addressMapper.toEntity(addressDto);
        address.setUser(user);

        addressRepository.save(address);
        user.setAddress(address);
        userRepository.save(user);

        return addressMapper.toDto(address);
    }

    @Transactional(readOnly = true)
    public AddressDto getAddressByUserEmail(String email) {
        User user = getUserByEmail(email);
        Address address = user.getAddress();
        if (address == null) {
            throw new ResourceNotFoundException("Address", "email", email);
        }
        return addressMapper.toDto(address);
    }

    @Transactional
    public AddressDto updateAddress(String email, AddressDto addressDto) {
        User user = getUserByEmail(email);
        Address address = user.getAddress();
        if (address == null) {
            throw new ResourceNotFoundException("Address", "email", email);
        }
        addressMapper.updateEntityFromDto(addressDto, address);

        return addressMapper.toDto(addressRepository.save(address));
    }

    @Transactional
    public void deleteAddress(String email){
        User user = getUserByEmail(email);
        Address address = user.getAddress();
        if (address == null) {
            throw new ResourceNotFoundException("Address", "email", email);
        }
        addressRepository.delete(address);
        user.setAddress(null);
        userRepository.save(user);
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }
}
