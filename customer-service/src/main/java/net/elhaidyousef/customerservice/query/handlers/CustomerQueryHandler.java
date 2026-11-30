package net.elhaidyousef.customerservice.query.handlers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.customerservice.query.entities.Customer;
import net.elhaidyousef.customerservice.query.queries.GetAllCustomersQuery;
import net.elhaidyousef.customerservice.query.queries.GetCustomerByIdQuery;
import net.elhaidyousef.customerservice.query.repositories.CustomerRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
@Service
@AllArgsConstructor
public class CustomerQueryHandler {
    private final CustomerRepository customerRepository;

    @QueryHandler
    public List<Customer> on(GetAllCustomersQuery query) {
        return customerRepository.findAll();
    }

    @QueryHandler
    public Customer on(GetCustomerByIdQuery query) {
        return customerRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }
}
