package com.example.order_service.controller;

import com.example.order_service.dddto.OrderDto;
import com.example.order_service.entity.OrderEntity;
import com.example.order_service.feign.CustomerClient;
import com.example.order_service.feign.ProductClient;
import com.example.order_service.repo.OrderRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductClient productClient;

    @Autowired
    private CustomerClient customerClient;

    // CREATE ORDER (single product)
    @PostMapping("/orders")
    public ResponseEntity<?> createOrder(@Valid @RequestBody OrderDto dto) {

        // Validate customer
        try {
            customerClient.getCustomerById(dto.getCustomerId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid customer ID");
        }

        // Validate product
        Map<String, Object> product;
        try {
            product = productClient.getProductById(dto.getProductId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid product ID: " + dto.getProductId());
        }

        // Get price
        double price = Double.parseDouble(product.get("price").toString());

        // total = price × quantity
        double total = price * dto.getQuantity();

        // Create order
        OrderEntity order = new OrderEntity();
        order.setCustomerId(dto.getCustomerId());
        order.setProductId(dto.getProductId());
        order.setQuantity(dto.getQuantity());
        order.setTotalAmount(total);

        OrderEntity saved = orderRepository.save(order);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // GET ALL ORDERS
    @GetMapping("/orders")
    public ResponseEntity<?> readAllOrders() {
        List<OrderEntity> list = orderRepository.findAll();
        return ResponseEntity.ok(list);
    }

    // GET ORDER BY ID
    @GetMapping("/orders/{id}")
    public ResponseEntity<?> readOrder(@PathVariable Long id) {
        Optional<OrderEntity> order = orderRepository.findById(id);

        if (order.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(order.get());
    }
}
