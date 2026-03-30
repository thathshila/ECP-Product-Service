package lk.ijse.productsservice.service.impl;


import lk.ijse.productsservice.dto.ProductDTO;
import lk.ijse.productsservice.entity.Product;
import lk.ijse.productsservice.mapper.ProductMapper;
import lk.ijse.productsservice.repository.ProductRepository;
import lk.ijse.productsservice.exception.ResourceNotFoundException;
import lk.ijse.productsservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;

    @Override
    public ProductDTO save(ProductDTO dto) {
        Product product = mapper.toEntity(dto);
        return mapper.toDTO(repo.save(product));
    }

    @Override
    public List<ProductDTO> getAll() {
        return repo.findAll().stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public ProductDTO getById(Long id) {
        Product product = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return mapper.toDTO(product);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public ProductDTO update(Long id, ProductDTO dto) {
        Product product = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        product.setName(dto.getName());
        product.setQuantity(dto.getQuantity());
        product.setUnitPrice(dto.getUnitPrice());
        product.setImageUrl(dto.getImageUrl());
        return mapper.toDTO(repo.save(product));
    }
}