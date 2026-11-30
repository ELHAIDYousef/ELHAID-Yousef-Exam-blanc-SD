package net.elhaidyousef.orderservice.commands.commands;

import lombok.Getter;
import java.util.Date;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class CreateOrderCommand extends BaseCommand<String> {
    private String customerId;
    private Date deliveryDate;
    private String deliveryAddress;

    public CreateOrderCommand(String id, String customerId, Date deliveryDate, String deliveryAddress) {
        super(id);
        this.customerId = customerId;
        this.deliveryDate = deliveryDate;
        this.deliveryAddress = deliveryAddress;
    }
}
