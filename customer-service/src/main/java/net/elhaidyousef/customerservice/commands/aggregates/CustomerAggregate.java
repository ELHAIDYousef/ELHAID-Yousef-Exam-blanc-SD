package net.elhaidyousef.customerservice.commands.aggregates;

import net.elhaidyousef.customerservice.commands.commands.CreateCustomerCommand;
import net.elhaidyousef.customerservice.config.CustomerConfigParams;
import net.elhaidyousef.customerservice.commands.commands.UpdateCustomerCommand;
import net.elhaidyousef.customerservice.events.CustomerCreatedEvent;
import net.elhaidyousef.customerservice.events.CustomerUpdatedEvent;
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
public class CustomerAggregate {
    @AggregateIdentifier
    private String customerId;
    private String name;
    private String address;
    private String email;
    private String phone;

    public CustomerAggregate() {
    }

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command, CustomerConfigParams params) {
        check(command.getName(), command.getEmail(), params);
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                command.getId(), command.getName(), command.getAddress(), command.getEmail(), command.getPhone()));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        this.customerId = event.getId();
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.phone = event.getPhone();
    }

    @CommandHandler
    public void handle(UpdateCustomerCommand command, CustomerConfigParams params) {
        check(command.getName(), command.getEmail(), params);
        AggregateLifecycle.apply(new CustomerUpdatedEvent(
                command.getId(), command.getName(), command.getAddress(), command.getEmail(), command.getPhone()));
    }

    @EventSourcingHandler
    public void on(CustomerUpdatedEvent event) {
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.phone = event.getPhone();
    }

    private void check(String name, String email, CustomerConfigParams params) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required");
        if (name.length() > params.getMaxNameLength()) throw new IllegalArgumentException("Name is longer than " + params.getMaxNameLength() + " characters");
        if (email == null || email.isBlank()) throw new IllegalArgumentException("Email is required");
    }
}
