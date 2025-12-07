package com.example.costumer_register_login.dto;


import lombok.Data;

@Data
public class CustomerRequest {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private String address;
}

