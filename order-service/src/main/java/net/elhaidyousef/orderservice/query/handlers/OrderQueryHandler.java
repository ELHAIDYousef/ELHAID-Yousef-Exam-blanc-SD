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
    public Order on(GetOrderByIdQuery query) {
        return enrich(orderRepository.findById(query.getId()).orElseThrow(() -> new RuntimeException("Order not found")));
    }

    @QueryHandler
    public List<Order> on(GetOrdersByCustomerQuery query) {
        return orderRepository.findByCustomerId(query.getCustomerId()).stream().map(this::enrich).toList();
    }

    @QueryHandler
    public Order on(WatchOrderQuery query) {
        return enrich(orderRepository.findById(query.getOrderId()).orElseThrow(() -> new RuntimeException("Order not found")));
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
