package net.elhaidyousef.inventoryservice.commands.commands;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class CreateProductCommand extends BaseCommand<String> {
    private String name;
    private double price;
    private int stockQuantity;
    private String categoryId;

    public CreateProductCommand(String id, String name, double price, int stockQuantity, String categoryId) {
        super(id);
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.categoryId = categoryId;
    }
}
