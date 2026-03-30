package lk.ijse.productsservice.mapper;


import lk.ijse.productsservice.dto.ProductDTO;
import lk.ijse.productsservice.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductDTO dto){
        return Product.builder()
                .id(dto.getId())
                .name(dto.getName())
                .quantity(dto.getQuantity())
                .unitPrice(dto.getUnitPrice())
                .imageUrl(dto.getImageUrl())
                .build();
    }

    public ProductDTO toDTO(Product entity){
        return ProductDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .quantity(entity.getQuantity())
                .unitPrice(entity.getUnitPrice())
                .imageUrl(entity.getImageUrl())
                .build();
    }
}