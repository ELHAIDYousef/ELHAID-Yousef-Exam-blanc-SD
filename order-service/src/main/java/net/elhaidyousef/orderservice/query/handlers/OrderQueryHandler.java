package net.elhaidyousef.orderservice.query.handlers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.orderservice.feign.CustomerRestClient;
import net.elhaidyousef.orderservice.feign.ProductRestClient;
import net.elhaidyousef.orderservice.query.entities.Order;
import net.elhaidyousef.orderservice.query.queries.*;
import net.elhaidyousef.orderservice.query.repositories.OrderRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 *
 * @author Yousef ELHAID
 */
@Service
@AllArgsConstructor
public class OrderQueryHandler {
    private final OrderRepository orderRepository;
    private final CustomerRestClient customerRestClient;
    private final ProductRestClient productRestClient;

    @QueryHandler
    public List<Order> on(GetAllOrdersQuery query) {
        return orderRepository.findAll().stream().map(this::enrich).toList();
    }

    @QueryHandler
    public Optional<Order> on(GetOrderByIdQuery query) {
        return orderRepository.findById(query.getId()).map(this::enrich);
    }

    @QueryHandler
    public List<Order> on(GetOrdersByCustomerQuery query) {
        return orderRepository.findByCustomerId(query.getCustomerId()).stream().map(this::enrich).toList();
    }

    @QueryHandler
    public Optional<Order> on(WatchOrderQuery query) {
        return orderRepository.findById(query.getOrderId()).map(this::enrich);
    }

    private Order enrich(Order order) {
        try {
            order.setCustomer(customerRestClient.findCustomerById(order.getCustomerId()));
        } catch (Exception ignored) {
        }
        order.getLines().forEach(line -> {
            try {
                line.setProduct(productRestClient.findProductById(line.getProductId()));
            } catch (Exception ignored) {
            }
        });
        return order;
    }
}
