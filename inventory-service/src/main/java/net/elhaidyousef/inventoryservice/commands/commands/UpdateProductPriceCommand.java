package net.elhaidyousef.inventoryservice.commands.commands;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class UpdateProductPriceCommand extends BaseCommand<String> {
    private double price;

    public UpdateProductPriceCommand(String id, double price) {
        super(id);
        this.price = price;
    }
}
