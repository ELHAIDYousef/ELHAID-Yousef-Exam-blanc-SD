package net.elhaidyousef.inventoryservice.events;

import lombok.Getter;
import net.elhaidyousef.inventoryservice.enums.ProductState;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class ProductCreatedEvent extends BaseEvent<String> {
    private String name;
    private double price;
    private int stockQuantity;
    private ProductState state;
    private String categoryId;

    public ProductCreatedEvent(String id, String name, double price, int stockQuantity, ProductState state, String categoryId) {
        super(id);
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.state = state;
        this.categoryId = categoryId;
    }
}
