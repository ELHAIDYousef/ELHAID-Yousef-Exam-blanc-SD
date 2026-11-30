package net.elhaidyousef.customerservice.commands.controllers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.customerservice.commands.commands.CreateCustomerCommand;
import net.elhaidyousef.customerservice.commands.commands.UpdateCustomerCommand;
import net.elhaidyousef.customerservice.commands.dto.CreateCustomerRequestDTO;
import net.elhaidyousef.customerservice.commands.dto.UpdateCustomerRequestDTO;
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
@RequestMapping("/commands/customers")
@AllArgsConstructor
public class CustomerCommandController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createCustomer(@RequestBody CreateCustomerRequestDTO request) {
        return commandGateway.send(new CreateCustomerCommand(
                UUID.randomUUID().toString(), request.getName(), request.getAddress(), request.getEmail(), request.getPhone()));
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<String> updateCustomer(@PathVariable String id, @RequestBody UpdateCustomerRequestDTO request) {
        return commandGateway.send(new UpdateCustomerCommand(
                id, request.getName(), request.getAddress(), request.getEmail(), request.getPhone()));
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
