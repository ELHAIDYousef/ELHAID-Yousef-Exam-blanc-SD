package net.elhaidyousef.customerservice.query.handlers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.customerservice.events.CustomerCreatedEvent;
import net.elhaidyousef.customerservice.events.CustomerUpdatedEvent;
import net.elhaidyousef.customerservice.query.entities.Customer;
import net.elhaidyousef.customerservice.query.repositories.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

/**
 *
 * @author Yousef ELHAID
 */
@Service
@AllArgsConstructor
public class CustomerEventHandler {
    private final CustomerRepository customerRepository;

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        customerRepository.save(Customer.builder()
                .id(event.getId())
                .name(event.getName())
                .address(event.getAddress())
                .email(event.getEmail())
                .phone(event.getPhone())
                .build());
    }

    @EventHandler
    public void on(CustomerUpdatedEvent event) {
        Customer customer = customerRepository.findById(event.getId()).orElseThrow();
        customer.setName(event.getName());
        customer.setAddress(event.getAddress());
        customer.setEmail(event.getEmail());
        customer.setPhone(event.getPhone());
        customerRepository.save(customer);
    }
}
