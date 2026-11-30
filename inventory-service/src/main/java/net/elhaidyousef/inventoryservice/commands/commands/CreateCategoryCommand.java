package net.elhaidyousef.inventoryservice.commands.commands;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class CreateCategoryCommand extends BaseCommand<String> {
    private String name;
    private String description;

    public CreateCategoryCommand(String id, String name, String description) {
        super(id);
        this.name = name;
        this.description = description;
    }
}
