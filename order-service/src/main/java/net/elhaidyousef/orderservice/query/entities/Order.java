package net.elhaidyousef.orderservice.query.entities;

import net.elhaidyousef.orderservice.enums.OrderStatus;
import net.elhaidyousef.orderservice.model.Customer;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    @Id
    private String id;
    private String customerId;
    private Date orderDate;
    private Date deliveryDate;
    private String deliveryAddress;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<OrderLine> lines = new ArrayList<>();
    @Transient
    private Customer customer;

    public double getTotal() {
        return lines.stream().mapToDouble(l -> l.getQuantity() * l.getUnitPrice() * (1 - l.getDiscount())).sum();
    }
}
