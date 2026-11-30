package net.elhaidyousef.inventoryservice.commands.commands;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class RemoveProductStockCommand extends BaseCommand<String> {
    private int quantity;

    public RemoveProductStockCommand(String id, int quantity) {
        super(id);
        this.quantity = quantity;
    }
}
