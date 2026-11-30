package net.elhaidyousef.orderservice.query.handlers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.orderservice.enums.OrderStatus;
import net.elhaidyousef.orderservice.events.*;
import net.elhaidyousef.orderservice.query.entities.Order;
import net.elhaidyousef.orderservice.query.entities.OrderLine;
import net.elhaidyousef.orderservice.query.queries.WatchOrderQuery;
import net.elhaidyousef.orderservice.query.repositories.OrderLineRepository;
import net.elhaidyousef.orderservice.query.repositories.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Service;

/**
 *
 * @author Yousef ELHAID
 */
@Service
@AllArgsConstructor
public class OrderEventHandler {
    private final OrderRepository orderRepository;
    private final OrderLineRepository orderLineRepository;
    private final QueryUpdateEmitter queryUpdateEmitter;

    @EventHandler
    public void on(OrderCreatedEvent event) {
        Order order = orderRepository.save(Order.builder()
                .id(event.getId())
                .customerId(event.getCustomerId())
                .orderDate(event.getOrderDate())
                .deliveryDate(event.getDeliveryDate())
                .deliveryAddress(event.getDeliveryAddress())
                .status(event.getStatus())
                .build());
        emit(order);
    }

    @EventHandler
    public void on(OrderLineAddedEvent event) {
        Order order = orderRepository.findById(event.getId()).orElseThrow();
        orderLineRepository.save(OrderLine.builder()
                .id(event.getLineId())
                .order(order)
                .productId(event.getProductId())
                .quantity(event.getQuantity())
                .unitPrice(event.getUnitPrice())
                .discount(event.getDiscount())
                .build());
        emit(orderRepository.findById(event.getId()).orElseThrow());
    }

    @EventHandler
    public void on(OrderLineRemovedEvent event) {
        orderLineRepository.deleteById(event.getLineId());
        emit(orderRepository.findById(event.getId()).orElseThrow());
    }

    @EventHandler
    public void on(OrderActivatedEvent event) {
        updateStatus(event.getId(), OrderStatus.ACTIVATED);
    }

    @EventHandler
    public void on(OrderStatusUpdatedEvent event) {
        updateStatus(event.getId(), event.getStatus());
    }

    private void updateStatus(String id, OrderStatus status) {
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus(status);
        emit(orderRepository.save(order));
    }

    private void emit(Order order) {
        queryUpdateEmitter.emit(WatchOrderQuery.class, query -> query.getOrderId().equals(order.getId()), order);
    }
}
