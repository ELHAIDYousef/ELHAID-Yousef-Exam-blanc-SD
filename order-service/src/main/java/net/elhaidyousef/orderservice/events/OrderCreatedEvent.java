package net.elhaidyousef.orderservice.events;

import lombok.Getter;
import java.util.Date;
import net.elhaidyousef.orderservice.enums.OrderStatus;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class OrderCreatedEvent extends BaseEvent<String> {
    private String customerId;
    private Date orderDate;
    private Date deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;

    public OrderCreatedEvent(String id, String customerId, Date orderDate, Date deliveryDate, String deliveryAddress, OrderStatus status) {
        super(id);
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.deliveryDate = deliveryDate;
        this.deliveryAddress = deliveryAddress;
        this.status = status;
    }
}
