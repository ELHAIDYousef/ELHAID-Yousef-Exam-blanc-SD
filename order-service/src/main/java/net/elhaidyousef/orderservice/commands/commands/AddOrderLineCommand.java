package net.elhaidyousef.orderservice.commands.commands;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class AddOrderLineCommand extends BaseCommand<String> {
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;

    public AddOrderLineCommand(String id, String productId, int quantity, double unitPrice, double discount) {
        super(id);
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.discount = discount;
    }
}
