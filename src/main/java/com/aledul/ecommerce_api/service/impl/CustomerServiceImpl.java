package com.aledul.ecommerce_api.service.impl;

import com.aledul.ecommerce_api.dto.AddressRequestDTO;
import com.aledul.ecommerce_api.dto.AddressResponseDTO;
import com.aledul.ecommerce_api.dto.CustomerRequestDTO;
import com.aledul.ecommerce_api.dto.CustomerResponseDTO;
import com.aledul.ecommerce_api.entity.Address;
import com.aledul.ecommerce_api.entity.Customer;

import com.aledul.ecommerce_api.entity.Role;
import com.aledul.ecommerce_api.entity.User;
import com.aledul.ecommerce_api.repository.CustomerRepository;
import com.aledul.ecommerce_api.repository.UserRepository;
import com.aledul.ecommerce_api.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository, UserRepository userRepository) {
        this.customerRepository = customerRepository;
        this.userRepository = userRepository;
    }

    @Override
    public CustomerResponseDTO createCustomer(CustomerRequestDTO requestDTO) {
        if (userRepository.findByEmail(requestDTO.email()).isPresent()){
            throw new IllegalArgumentException("El email ya esta registrado");
        }

        User user = new User();
        user.setEmail(requestDTO.email());
        user.setPassword(requestDTO.password());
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

        Customer savedCustomer = customerRepository.save(customer);

        return toResponseDTO(savedCustomer);
    }

    @Override
    public List<CustomerResponseDTO> getCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }


    @Override
    public CustomerResponseDTO findCustomerById(UUID id) {
        return customerRepository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("El cliente con id: " +id+ " No existe"));
    }

    @Override
    public CustomerResponseDTO updateCustomer(UUID id, CustomerRequestDTO requestDTO) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("El cliente no existe"));

        List<Address> addressEntities = requestDTO.addresses().stream()
                .map(addressRequestDTO ->
                        toAddressEntity(addressRequestDTO, customer))
                .toList();

        customer.setName(requestDTO.name());
        customer.setPhoneNumber(requestDTO.phoneNumber());
        customer.setAddresses(addressEntities);

        return toResponseDTO(customerRepository.save(customer));
    }

    @Override
    public void deleteCustomer(UUID id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("El cliente no existe"));
        customer.setIsActive(false);
        customerRepository.save(customer);
    }


    private CustomerResponseDTO toResponseDTO(Customer customer){
        List<AddressResponseDTO> addresses = customer.getAddresses()
                .stream()
                .map(a -> new AddressResponseDTO(
                        a.getId(),
                        a.getStreet(),
                        a.getExternalNumber(),
                        a.getInternalNumber(),
                        a.getZipCode(),
                        a.getState(),
                        a.getCity(),
                        a.getCountry(),
                        a.getNeighborhood(),
                        a.getTypeOfAddress(),
                        a.getReferences()
                )).toList();
        return new CustomerResponseDTO(
                customer.getId(),
                customer.getName(),
                customer.getUser().getEmail(),
                customer.getPhoneNumber(),
                customer.getIsActive(),
                addresses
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
