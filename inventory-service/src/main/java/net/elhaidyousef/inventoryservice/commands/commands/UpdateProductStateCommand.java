package net.elhaidyousef.inventoryservice.commands.commands;

import lombok.Getter;
import net.elhaidyousef.inventoryservice.enums.ProductState;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class UpdateProductStateCommand extends BaseCommand<String> {
    private ProductState state;

    public UpdateProductStateCommand(String id, ProductState state) {
        super(id);
        this.state = state;
    }
}
