package com.example.prouct_service.service;

import com.example.prouct_service.dto.ProductDto;
import com.example.prouct_service.entity.ProductEntity;
import com.example.prouct_service.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    // INSERT PRODUCT
    public ProductEntity insertProduct(ProductDto dto) {

        ProductEntity entity = new ProductEntity();
        entity.setProductName(dto.getProductName());
        entity.setDescription(dto.getDescription());
        entity.setPrice(dto.getPrice());
        entity.setStock(dto.getStock());

        return repository.save(entity);
    }

    // READ ALL
    public List<ProductEntity> readAll() {
        List<ProductEntity> list = new ArrayList<>();
        repository.findAll().forEach(list::add);
        return list;
    }

    // READ BY ID
    public Optional<ProductEntity> readById(Long id) {
        return repository.findById(id);
    }

    // FULL UPDATE
    public ProductEntity fullUpdate(ProductEntity entity, ProductDto dto) {

        entity.setProductName(dto.getProductName());
        entity.setDescription(dto.getDescription());
        entity.setPrice(dto.getPrice());
        entity.setStock(dto.getStock());

        return repository.save(entity);
    }

    // PATCH VALIDATION
    public List<String> patchValidate(Map<String, Object> fields) {

        List<String> errors = new ArrayList<>();
        List<String> allowed = List.of("productName", "description", "price", "stock");

        for (String key : fields.keySet()) {
            if (!allowed.contains(key)) {
                errors.add("invalid field: " + key);
            }
        }

        return errors;
    }

    // PARTIAL UPDATE
    public ProductEntity partialUpdate(ProductEntity entity, Map<String, Object> fields) {

        if (fields.containsKey("productName")) {
            entity.setProductName(fields.get("productName").toString());
        }

        if (fields.containsKey("description")) {
            entity.setDescription(fields.get("description").toString());
        }

        if (fields.containsKey("price")) {
            entity.setPrice(Double.valueOf(fields.get("price").toString()));
        }

        if (fields.containsKey("stock")) {
            entity.setStock(Integer.valueOf(fields.get("stock").toString()));
        }

        return repository.save(entity);
    }
}