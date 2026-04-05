package com.aledul.ecommerce_api.service.impl;

import com.aledul.ecommerce_api.dto.*;
import com.aledul.ecommerce_api.entity.Address;
import com.aledul.ecommerce_api.entity.Customer;
import com.aledul.ecommerce_api.entity.Role;
import com.aledul.ecommerce_api.entity.User;
import com.aledul.ecommerce_api.repository.CustomerRepository;
import com.aledul.ecommerce_api.repository.UserRepository;
import com.aledul.ecommerce_api.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager  authenticationManager;

    public AuthServiceImpl(UserRepository userRepository, CustomerRepository customerRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @Transactional
    @Override
    public AuthResponseDTO register(RegisterRequestDTO requestDTO) {
        if(userRepository.findByEmail(requestDTO.email()).isPresent())
            throw new IllegalArgumentException("El email ya esta registrado");
        User user = new User();
        user.setEmail(requestDTO.email());
        user.setPassword(passwordEncoder.encode(requestDTO.password()));
        user.setUserRole(Role.CUSTOMER);

        Customer customer = new Customer();
        customer.setName(requestDTO.name());
        customer.setPhoneNumber(requestDTO.phoneNumber());
        customer.setUser(user);

        List<Address> addressEntities = requestDTO.addresses().stream()
                .map(addressRequestDTO ->
                        toAddressEntity(addressRequestDTO,customer)
                ).toList();

        customer.setAddresses(addressEntities);

        customerRepository.save(customer);
        String token = jwtService.generateToken(user);

        return toResponseDTO(user, token);
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO requestDTO) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(requestDTO.email(), requestDTO.password())
        );

        User user = userRepository.findByEmail(requestDTO.email())
                .orElseThrow(()-> new IllegalArgumentException("Usuario no encontrado"));

        String token = jwtService.generateToken(user);
        return toResponseDTO(user, token);
    }

    private AuthResponseDTO toResponseDTO(User user, String token){
        return new AuthResponseDTO(
                token,
                user.getEmail(),
                user.getUserRole().name()
        );
    }

    private Address toAddressEntity(AddressRequestDTO dto, Customer customer){
        Address address = new Address();
        address.setStreet(dto.street());
        address.setExternalNumber(dto.externalNumber());
        address.setInternalNumber(dto.internalNumber());
        address.setZipCode(dto.zipCode());
        address.setState(dto.state());
        address.setCity(dto.city());
        address.setCountry(dto.country());
        address.setNeighborhood(dto.neighborhood());
        address.setTypeOfAddress(dto.typeOfAddress());
        address.setReferences(dto.references());
        address.setCustomer(customer);
        return address;
    }
}
