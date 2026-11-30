package net.elhaidyousef.orderservice.query.controllers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.orderservice.query.entities.Order;
import net.elhaidyousef.orderservice.query.queries.*;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.queryhandling.SubscriptionQueryResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;


import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 *
 * @author Yousef ELHAID
 */
@RestController
@RequestMapping("/query/orders")
@AllArgsConstructor
public class OrderQueryController {
    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Order>> orders() {
        return queryGateway.query(new GetAllOrdersQuery(), ResponseTypes.multipleInstancesOf(Order.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<Order> orderById(@PathVariable String id) {
        return queryGateway.query(new GetOrderByIdQuery(id), ResponseTypes.optionalInstanceOf(Order.class))
                .thenApply(result -> result.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found")));
    }

    @GetMapping("/customer/{customerId}")
    public CompletableFuture<List<Order>> ordersByCustomer(@PathVariable String customerId) {
        return queryGateway.query(new GetOrdersByCustomerQuery(customerId), ResponseTypes.multipleInstancesOf(Order.class));
    }

    @GetMapping(value = "/watch/{id}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Order> watch(@PathVariable String id) {
        SubscriptionQueryResult<Optional<Order>, Order> result = queryGateway.subscriptionQuery(
                new WatchOrderQuery(id), ResponseTypes.optionalInstanceOf(Order.class), ResponseTypes.instanceOf(Order.class));
        Flux<Order> initial = result.initialResult().flatMapMany(order -> order
                .map(Flux::just)
                .orElseGet(() -> Flux.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"))));
        return initial.concatWith(result.updates()).doFinally(signal -> result.close());
    }
}
