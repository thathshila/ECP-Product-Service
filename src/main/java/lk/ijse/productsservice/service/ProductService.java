package lk.ijse.productsservice.service;


import lk.ijse.productsservice.dto.ProductDTO;

import java.util.List;

public interface ProductService {
    ProductDTO save(ProductDTO dto);
    List<ProductDTO> getAll();
    ProductDTO getById(Long id);
    void delete(Long id);
    ProductDTO update(Long id, ProductDTO dto);
}