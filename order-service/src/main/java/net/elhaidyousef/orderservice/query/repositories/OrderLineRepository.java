package net.elhaidyousef.orderservice.query.repositories;

import net.elhaidyousef.orderservice.query.entities.OrderLine;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Yousef ELHAID
 */
public interface OrderLineRepository extends JpaRepository<OrderLine, String> {
}
