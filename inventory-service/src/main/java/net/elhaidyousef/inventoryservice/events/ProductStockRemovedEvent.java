package net.elhaidyousef.inventoryservice.events;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class ProductStockRemovedEvent extends BaseEvent<String> {
    private int quantity;

    public ProductStockRemovedEvent(String id, int quantity) {
        super(id);
        this.quantity = quantity;
    }
}
