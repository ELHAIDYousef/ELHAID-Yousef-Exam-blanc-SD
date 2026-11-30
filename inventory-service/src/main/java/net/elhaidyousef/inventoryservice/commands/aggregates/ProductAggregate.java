package net.elhaidyousef.inventoryservice.commands.aggregates;

import net.elhaidyousef.inventoryservice.commands.commands.*;
import net.elhaidyousef.inventoryservice.commands.exceptions.ProductDiscontinuedException;
import net.elhaidyousef.inventoryservice.commands.exceptions.StockNotSufficientException;
import net.elhaidyousef.inventoryservice.enums.ProductState;
import net.elhaidyousef.inventoryservice.events.*;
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
public class ProductAggregate {
    @AggregateIdentifier
    private String productId;
    private String name;
    private double price;
    private int stockQuantity;
    private ProductState state;
    private String categoryId;

    public ProductAggregate() {
    }

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        if (command.getName() == null || command.getName().isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }
        checkPrice(command.getPrice());
        if (command.getStockQuantity() < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }
        if (command.getCategoryId() == null || command.getCategoryId().isBlank()) {
            throw new IllegalArgumentException("Category is required");
        }
        ProductState initialState = command.getStockQuantity() > 0 ? ProductState.AVAILABLE : ProductState.OUT_OF_STOCK;
        AggregateLifecycle.apply(new ProductCreatedEvent(command.getId(), command.getName(), command.getPrice(),
                command.getStockQuantity(), initialState, command.getCategoryId()));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.productId = event.getId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.stockQuantity = event.getStockQuantity();
        this.state = event.getState();
        this.categoryId = event.getCategoryId();
    }

    @CommandHandler
    public void handle(UpdateProductPriceCommand command) {
        checkPrice(command.getPrice());
        AggregateLifecycle.apply(new ProductPriceUpdatedEvent(command.getId(), command.getPrice()));
    }

    @EventSourcingHandler
    public void on(ProductPriceUpdatedEvent event) {
        this.price = event.getPrice();
    }

    @CommandHandler
    public void handle(AddProductStockCommand command) {
        checkQuantity(command.getQuantity());
        checkNotDiscontinued();
        AggregateLifecycle.apply(new ProductStockAddedEvent(command.getId(), command.getQuantity()));
    }

    @EventSourcingHandler
    public void on(ProductStockAddedEvent event) {
        this.stockQuantity += event.getQuantity();
        if (this.state == ProductState.OUT_OF_STOCK) {
            this.state = ProductState.AVAILABLE;
        }
    }

    @CommandHandler
    public void handle(RemoveProductStockCommand command) {
        checkQuantity(command.getQuantity());
        checkNotDiscontinued();
        if (command.getQuantity() > stockQuantity) {
            throw new StockNotSufficientException("Not enough stock for product " + name
                    + ": requested " + command.getQuantity() + ", available " + stockQuantity);
        }
        AggregateLifecycle.apply(new ProductStockRemovedEvent(command.getId(), command.getQuantity()));
    }

    @EventSourcingHandler
    public void on(ProductStockRemovedEvent event) {
        this.stockQuantity -= event.getQuantity();
        if (this.stockQuantity == 0 && this.state == ProductState.AVAILABLE) {
            this.state = ProductState.OUT_OF_STOCK;
        }
    }

    @CommandHandler
    public void handle(UpdateProductStateCommand command) {
        if (command.getState() == null) {
            throw new IllegalArgumentException("State is required");
        }
        AggregateLifecycle.apply(new ProductStateUpdatedEvent(command.getId(), command.getState()));
    }

    @EventSourcingHandler
    public void on(ProductStateUpdatedEvent event) {
        this.state = event.getState();
    }

    private void checkPrice(double price) {
        if (price <= 0) throw new IllegalArgumentException("Price must be greater than 0");
    }

    private void checkQuantity(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be greater than 0");
    }

    private void checkNotDiscontinued() {
        if (state == ProductState.DISCONTINUED) {
            throw new ProductDiscontinuedException("Product " + name + " is discontinued");
        }
    }
}
