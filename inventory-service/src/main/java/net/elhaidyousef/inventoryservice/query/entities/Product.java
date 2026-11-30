package net.elhaidyousef.inventoryservice.query.entities;

import net.elhaidyousef.inventoryservice.enums.ProductState;
import jakarta.persistence.*;
import lombok.*;

/**
 *
 * @author Yousef ELHAID
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    private String id;
    private String name;
    private double price;
    private int stockQuantity;
    @Enumerated(EnumType.STRING)
    private ProductState state;
    @ManyToOne
    private Category category;
}
