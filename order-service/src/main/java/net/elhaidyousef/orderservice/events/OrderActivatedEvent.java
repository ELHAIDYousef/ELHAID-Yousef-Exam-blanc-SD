package net.elhaidyousef.orderservice.events;

import lombok.Getter;
import java.util.Map;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class OrderActivatedEvent extends BaseEvent<String> {
    private String customerId;
    private double total;
    private Map<String, Integer> productQuantities;

    public OrderActivatedEvent(String id, String customerId, double total, Map<String, Integer> productQuantities) {
        super(id);
        this.customerId = customerId;
        this.total = total;
        this.productQuantities = productQuantities;
    }
}
