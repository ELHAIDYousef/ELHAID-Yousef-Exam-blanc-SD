package net.elhaidyousef.orderservice.commands.aggregates;

import feign.FeignException;
import net.elhaidyousef.orderservice.commands.commands.*;
import net.elhaidyousef.orderservice.commands.exceptions.*;
import net.elhaidyousef.orderservice.enums.OrderStatus;
import net.elhaidyousef.orderservice.events.*;
import net.elhaidyousef.orderservice.feign.CustomerRestClient;
import net.elhaidyousef.orderservice.feign.ProductRestClient;
import net.elhaidyousef.orderservice.model.Product;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.modelling.command.AggregateMember;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 *
 * @author Yousef ELHAID
 */
@Aggregate
public class OrderAggregate {
    @AggregateIdentifier
    private String orderId;
    private String customerId;
    private OrderStatus status;
    @AggregateMember
    private Map<String, OrderLineMember> orderLines = new HashMap<>();

    public OrderAggregate() {
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command, CustomerRestClient customerRestClient) {
        if (command.getCustomerId() == null || command.getCustomerId().isBlank()) {
            throw new IllegalArgumentException("Customer is required");
        }
        if (command.getDeliveryAddress() == null || command.getDeliveryAddress().isBlank()) {
            throw new IllegalArgumentException("Delivery address is required");
        }
        try {
            customerRestClient.findCustomerById(command.getCustomerId());
        } catch (FeignException.NotFound | FeignException.InternalServerError e) {
            throw new CustomerNotFoundException("Customer " + command.getCustomerId() + " not found");
        }
        AggregateLifecycle.apply(new OrderCreatedEvent(command.getId(), command.getCustomerId(), new Date(),
                command.getDeliveryDate(), command.getDeliveryAddress(), OrderStatus.CREATED));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.orderId = event.getId();
        this.customerId = event.getCustomerId();
        this.status = event.getStatus();
    }

    @CommandHandler
    public void handle(AddOrderLineCommand command, ProductRestClient productRestClient) {
        checkEditable();
        if (command.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        if (command.getDiscount() < 0 || command.getDiscount() > 1) {
            throw new IllegalArgumentException("Discount must be between 0 and 1");
        }
        Product product;
        try {
            product = productRestClient.findProductById(command.getProductId());
        } catch (FeignException.NotFound | FeignException.InternalServerError e) {
            throw new ProductNotAvailableException("Product " + command.getProductId() + " not found");
        }
        if ("DISCONTINUED".equals(product.getState())) {
            throw new ProductNotAvailableException("Product " + product.getName() + " is discontinued");
        }
        double unitPrice = command.getUnitPrice() > 0 ? command.getUnitPrice() : product.getPrice();
        AggregateLifecycle.apply(new OrderLineAddedEvent(command.getId(), UUID.randomUUID().toString(),
                command.getProductId(), command.getQuantity(), unitPrice, command.getDiscount()));
    }

    @EventSourcingHandler
    public void on(OrderLineAddedEvent event) {
        orderLines.put(event.getLineId(), new OrderLineMember(event.getLineId(), event.getProductId(),
                event.getQuantity(), event.getUnitPrice(), event.getDiscount()));
    }

    @CommandHandler
    public void handle(RemoveOrderLineCommand command) {
        checkEditable();
        if (!orderLines.containsKey(command.getLineId())) {
            throw new OrderLineNotFoundException("Order line " + command.getLineId() + " not found");
        }
        AggregateLifecycle.apply(new OrderLineRemovedEvent(command.getId(), command.getLineId()));
    }

    @EventSourcingHandler
    public void on(OrderLineRemovedEvent event) {
        orderLines.remove(event.getLineId());
    }

    private void checkEditable() {
        if (status != OrderStatus.CREATED) {
            throw new OrderNotEditableException("Order " + orderId + " is " + status + " and cannot be edited");
        }
    }
}
