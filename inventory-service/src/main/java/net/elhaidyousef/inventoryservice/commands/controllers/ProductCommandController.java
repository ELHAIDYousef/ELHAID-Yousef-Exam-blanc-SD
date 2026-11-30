package net.elhaidyousef.inventoryservice.commands.controllers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.inventoryservice.commands.commands.*;
import net.elhaidyousef.inventoryservice.commands.dto.*;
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
@RequestMapping("/commands/products")
@AllArgsConstructor
public class ProductCommandController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createProduct(@RequestBody CreateProductRequestDTO request) {
        return commandGateway.send(new CreateProductCommand(UUID.randomUUID().toString(), request.getName(),
                request.getPrice(), request.getStockQuantity(), request.getCategoryId()));
    }

    @PutMapping("/updatePrice/{id}")
    public CompletableFuture<String> updatePrice(@PathVariable String id, @RequestBody UpdateProductPriceRequestDTO request) {
        return commandGateway.send(new UpdateProductPriceCommand(id, request.getPrice()));
    }

    @PutMapping("/addStock/{id}")
    public CompletableFuture<String> addStock(@PathVariable String id, @RequestBody ProductStockRequestDTO request) {
        return commandGateway.send(new AddProductStockCommand(id, request.getQuantity()));
    }

    @PutMapping("/removeStock/{id}")
    public CompletableFuture<String> removeStock(@PathVariable String id, @RequestBody ProductStockRequestDTO request) {
        return commandGateway.send(new RemoveProductStockCommand(id, request.getQuantity()));
    }

    @PutMapping("/updateState/{id}")
    public CompletableFuture<String> updateState(@PathVariable String id, @RequestBody UpdateProductStateRequestDTO request) {
        return commandGateway.send(new UpdateProductStateCommand(id, request.getState()));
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
