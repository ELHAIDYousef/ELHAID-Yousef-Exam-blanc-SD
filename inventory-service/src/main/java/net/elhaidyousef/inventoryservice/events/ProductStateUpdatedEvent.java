package net.elhaidyousef.inventoryservice.events;

import lombok.Getter;
import net.elhaidyousef.inventoryservice.enums.ProductState;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class ProductStateUpdatedEvent extends BaseEvent<String> {
    private ProductState state;

    public ProductStateUpdatedEvent(String id, ProductState state) {
        super(id);
        this.state = state;
    }
}
