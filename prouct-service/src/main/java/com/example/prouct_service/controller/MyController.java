package com.example.prouct_service.controller;

import com.example.prouct_service.dto.ProductDto;
import com.example.prouct_service.entity.ProductEntity;
import com.example.prouct_service.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/prod/")
public class MyController {

    @Autowired
    private ProductService productService;

    // CREATE PRODUCT
    @PostMapping("products")
    @ResponseBody
    public ResponseEntity<?> insertProduct(@Valid @RequestBody ProductDto dto)
    {
        ProductEntity product = productService.insertProduct(dto);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

    // GET ALL PRODUCTS
    @GetMapping("/products")
    @ResponseBody
    public ResponseEntity<List<ProductEntity>> readAllProducts()
    {
        List<ProductEntity> list = productService.readAll();
        return ResponseEntity.ok(list);
    }

    // GET PRODUCT BY ID
    @GetMapping("/products/{id}")
    @ResponseBody
    public ResponseEntity<?> readProductById(@PathVariable Long id)
    {
        Optional<ProductEntity> product = productService.readById(id);

        if(product.isEmpty())
        {
            return ResponseEntity.notFound().build();
        }
        else
        {
            return ResponseEntity.ok(product.get());
        }
    }

    // FULL UPDATE (PUT)
    @PutMapping("/products/{id}")
    @ResponseBody
    public ResponseEntity<?> fullUpdateProduct(@PathVariable Long id, @Valid @RequestBody ProductDto dto)
    {
        Optional<ProductEntity> product = productService.readById(id);

        if(product.isEmpty())
        {
            return ResponseEntity.notFound().build();
        }
        else
        {
            ProductEntity updated = productService.fullUpdate(product.get(), dto);
            return ResponseEntity.ok(updated);
        }
    }

    // PARTIAL UPDATE (PATCH)
    @PatchMapping("/products/{id}")
    @ResponseBody
    public ResponseEntity<?> partialUpdateProduct(@PathVariable Long id, @RequestBody Map<String,Object> fields)
    {
        List<String> errorList = productService.patchValidate(fields);

        if(errorList.isEmpty())
        {
            Optional<ProductEntity> product = productService.readById(id);

            if(product.isEmpty())
            {
                return ResponseEntity.notFound().build();
            }
            else
            {
                ProductEntity updated = productService.partialUpdate(product.get(), fields);
                return ResponseEntity.ok(updated);
            }
        }
        else
        {
            return ResponseEntity.badRequest().body(errorList);
        }
    }
}
