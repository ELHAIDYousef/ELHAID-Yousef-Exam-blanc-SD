package net.elhaidyousef.customerservice.query.repositories;

import net.elhaidyousef.customerservice.query.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Yousef ELHAID
 */
public interface CustomerRepository extends JpaRepository<Customer, String> {
}
