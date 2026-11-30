package net.elhaidyousef.inventoryservice.events;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class CategoryCreatedEvent extends BaseEvent<String> {
    private String name;
    private String description;

    public CategoryCreatedEvent(String id, String name, String description) {
        super(id);
        this.name = name;
        this.description = description;
    }
}
