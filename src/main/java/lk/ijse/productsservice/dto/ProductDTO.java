package lk.ijse.productsservice.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDTO {
    private Long id;
    private String name;
    private String quantity;
    private double unitPrice;
    private String imageUrl;
}