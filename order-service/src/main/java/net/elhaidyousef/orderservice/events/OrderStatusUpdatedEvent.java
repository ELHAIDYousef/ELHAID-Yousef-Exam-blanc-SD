package net.elhaidyousef.orderservice.events;

import lombok.Getter;
import net.elhaidyousef.orderservice.enums.OrderStatus;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class OrderStatusUpdatedEvent extends BaseEvent<String> {
    private OrderStatus status;

    public OrderStatusUpdatedEvent(String id, OrderStatus status) {
        super(id);
        this.status = status;
    }
}
