package net.elhaidyousef.inventoryservice.events;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class ProductPriceUpdatedEvent extends BaseEvent<String> {
    private double price;

    public ProductPriceUpdatedEvent(String id, double price) {
        super(id);
        this.price = price;
    }
}
