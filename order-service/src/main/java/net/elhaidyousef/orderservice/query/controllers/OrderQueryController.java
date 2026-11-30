package net.elhaidyousef.orderservice.query.controllers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.orderservice.query.entities.Order;
import net.elhaidyousef.orderservice.query.queries.*;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.queryhandling.SubscriptionQueryResult;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.List;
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
        return queryGateway.query(new GetOrderByIdQuery(id), ResponseTypes.instanceOf(Order.class));
    }

    @GetMapping("/customer/{customerId}")
    public CompletableFuture<List<Order>> ordersByCustomer(@PathVariable String customerId) {
        return queryGateway.query(new GetOrdersByCustomerQuery(customerId), ResponseTypes.multipleInstancesOf(Order.class));
    }

    @GetMapping(value = "/watch/{id}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Order> watch(@PathVariable String id) {
        SubscriptionQueryResult<Order, Order> result = queryGateway.subscriptionQuery(
                new WatchOrderQuery(id), ResponseTypes.instanceOf(Order.class), ResponseTypes.instanceOf(Order.class));
        return result.initialResult().concatWith(result.updates()).doFinally(signal -> result.close());
    }
}
