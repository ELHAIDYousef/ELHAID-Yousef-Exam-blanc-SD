package net.elhaidyousef.inventoryservice.events;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class ProductStockAddedEvent extends BaseEvent<String> {
    private int quantity;

    public ProductStockAddedEvent(String id, int quantity) {
        super(id);
        this.quantity = quantity;
    }
}
