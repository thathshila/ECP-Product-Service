package lk.ijse.productsservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PostgreSQL SERIAL
    private Long id;
    private String name;
    private String quantity;
    private double unitPrice;
    private String imageUrl;
}