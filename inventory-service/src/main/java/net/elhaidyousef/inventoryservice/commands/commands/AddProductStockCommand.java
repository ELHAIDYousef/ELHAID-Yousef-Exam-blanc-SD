package net.elhaidyousef.inventoryservice.commands.commands;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class AddProductStockCommand extends BaseCommand<String> {
    private int quantity;

    public AddProductStockCommand(String id, int quantity) {
        super(id);
        this.quantity = quantity;
    }
}
