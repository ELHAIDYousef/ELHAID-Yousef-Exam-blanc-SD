package net.elhaidyousef.orderservice.events;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class OrderLineAddedEvent extends BaseEvent<String> {
    private String lineId;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;

    public OrderLineAddedEvent(String id, String lineId, String productId, int quantity, double unitPrice, double discount) {
        super(id);
        this.lineId = lineId;
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.discount = discount;
    }
}
