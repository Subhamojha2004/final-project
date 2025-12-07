package com.example.costumer_register_login.service;


import com.example.costumer_register_login.dto.CustomerRequest;
import com.example.costumer_register_login.entity.Customer;
import com.example.costumer_register_login.repository.CustomerRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ModelMapper modelMapper;

    public Customer registerCustomer(CustomerRequest customerRequest) {

        Customer customer = modelMapper.map(customerRequest, Customer.class);
        customer.setPassword(passwordEncoder.encode(customerRequest.getPassword()));
        customer.setCreatedAt(LocalDateTime.now());

        return repository.save(customer);
    }
}
