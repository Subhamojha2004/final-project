package com.example.costumer_register_login.controller;


import com.example.costumer_register_login.dto.CustomerRequest;
import com.example.costumer_register_login.entity.Customer;
import com.example.costumer_register_login.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @PostMapping("/register")
    public ResponseEntity<?> registerCustomer(@RequestBody CustomerRequest request) {
        Customer saved = service.registerCustomer(request);
        if(null!=saved)
            return ResponseEntity.ok(saved);
        else
            return ResponseEntity.internalServerError().build();
    }
    @GetMapping("/basicauth")
    public ResponseEntity<?> checkauth()
    {
        return ResponseEntity.ok("subham");
    }
}
