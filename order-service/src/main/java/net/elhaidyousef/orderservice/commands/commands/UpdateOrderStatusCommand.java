package net.elhaidyousef.orderservice.commands.commands;

import lombok.Getter;
import net.elhaidyousef.orderservice.enums.OrderStatus;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class UpdateOrderStatusCommand extends BaseCommand<String> {
    private OrderStatus status;

    public UpdateOrderStatusCommand(String id, OrderStatus status) {
        super(id);
        this.status = status;
    }
}
