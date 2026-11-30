package net.elhaidyousef.orderservice.commands.controllers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.orderservice.commands.commands.*;
import net.elhaidyousef.orderservice.commands.dto.*;
import org.axonframework.commandhandling.CommandExecutionException;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

/**
 *
 * @author Yousef ELHAID
 */
@RestController
@RequestMapping("/commands/orders")
@AllArgsConstructor
public class OrderCommandController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createOrder(@RequestBody CreateOrderRequestDTO request) {
        return commandGateway.send(new CreateOrderCommand(UUID.randomUUID().toString(),
                request.getCustomerId(), request.getDeliveryDate(), request.getDeliveryAddress()));
    }

    @PutMapping("/addLine/{id}")
    public CompletableFuture<String> addLine(@PathVariable String id, @RequestBody AddOrderLineRequestDTO request) {
        return commandGateway.send(new AddOrderLineCommand(id, request.getProductId(), request.getQuantity(),
                request.getUnitPrice(), request.getDiscount()));
    }

    @DeleteMapping("/removeLine/{id}/{lineId}")
    public CompletableFuture<String> removeLine(@PathVariable String id, @PathVariable String lineId) {
        return commandGateway.send(new RemoveOrderLineCommand(id, lineId));
    }

    @PutMapping("/activate/{id}")
    public CompletableFuture<String> activate(@PathVariable String id) {
        return commandGateway.send(new ActivateOrderCommand(id));
    }

    @PutMapping("/updateStatus/{id}")
    public CompletableFuture<String> updateStatus(@PathVariable String id, @RequestBody UpdateOrderStatusRequestDTO request) {
        return commandGateway.send(new UpdateOrderStatusCommand(id, request.getStatus()));
    }

    @GetMapping("/events/{id}")
    public Stream<Object> eventStore(@PathVariable String id) {
        return eventStore.readEvents(id).asStream().map(Object.class::cast);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        HttpStatus status = exception instanceof CommandExecutionException || exception instanceof IllegalArgumentException
                ? HttpStatus.BAD_REQUEST : HttpStatus.INTERNAL_SERVER_ERROR;
        return new ResponseEntity<>(exception.getMessage(), status);
    }
}
