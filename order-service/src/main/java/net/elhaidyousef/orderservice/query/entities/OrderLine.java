package net.elhaidyousef.orderservice.query.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import net.elhaidyousef.orderservice.model.Product;
import jakarta.persistence.*;
import lombok.*;

/**
 *
 * @author Yousef ELHAID
 */
@Entity
@Table(name = "order_lines")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderLine {
    @Id
    private String id;
    @ManyToOne
    @JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Order order;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;
    @Transient
    private Product product;
}
