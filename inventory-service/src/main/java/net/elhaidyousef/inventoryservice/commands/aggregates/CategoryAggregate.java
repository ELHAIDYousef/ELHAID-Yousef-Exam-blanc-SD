package net.elhaidyousef.inventoryservice.commands.aggregates;

import net.elhaidyousef.inventoryservice.commands.commands.CreateCategoryCommand;
import net.elhaidyousef.inventoryservice.events.CategoryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

/**
 *
 * @author Yousef ELHAID
 */
@Aggregate
public class CategoryAggregate {
    @AggregateIdentifier
    private String categoryId;
    private String name;
    private String description;

    public CategoryAggregate() {
    }

    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand command) {
        if (command.getName() == null || command.getName().isBlank()) {
            throw new IllegalArgumentException("Category name is required");
        }
        AggregateLifecycle.apply(new CategoryCreatedEvent(command.getId(), command.getName(), command.getDescription()));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        this.categoryId = event.getId();
        this.name = event.getName();
        this.description = event.getDescription();
    }
}
