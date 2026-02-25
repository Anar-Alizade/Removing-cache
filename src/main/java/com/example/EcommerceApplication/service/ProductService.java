package com.example.EcommerceApplication.service;

import com.example.EcommerceApplication.mapper.ProductMapper;
import com.example.EcommerceApplication.model.dto.ProductDto;
import com.example.EcommerceApplication.model.entity.ProductEntity;
import com.example.EcommerceApplication.repository.DatabaseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final DatabaseRepository databaseRepository;
    private final ProductMapper productMapper;

    public ProductService(DatabaseRepository databaseRepository, ProductMapper productMapper) {
        this.databaseRepository = databaseRepository;
        this.productMapper = productMapper;
    }

    public ProductDto save(ProductDto dto) {
        ProductEntity entity = productMapper.toEntity(dto);
        ProductEntity savedEntity = databaseRepository.save(entity);
        return productMapper.toDto(savedEntity);

    }

    public ProductDto findById(Long id) {
        ProductEntity entity = databaseRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toDto(entity);
    }

    public ProductDto update(ProductDto dto, Long id) {
        ProductEntity entity = databaseRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        entity.setName(dto.getFullname());
        entity.setPrice(dto.getPrice());
        return productMapper.toDto(databaseRepository.save(entity));
    }


    public String delete(Long id) {
        databaseRepository.deleteById(id);
        return "Product deleted successfully";
    }

    public List<ProductDto> findAll() {

        return databaseRepository.findAll()
                .stream()
                .map(productMapper::toDto)
                .toList();


    }
}

