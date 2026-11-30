package net.elhaidyousef.orderservice.query.repositories;

import net.elhaidyousef.orderservice.query.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
public interface OrderRepository extends JpaRepository<Order, String> {
    List<Order> findByCustomerId(String customerId);
}
