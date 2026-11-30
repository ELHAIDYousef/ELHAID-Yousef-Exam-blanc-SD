package net.elhaidyousef.inventoryservice.commands.controllers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.inventoryservice.commands.commands.CreateCategoryCommand;
import net.elhaidyousef.inventoryservice.commands.dto.CreateCategoryRequestDTO;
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
@RequestMapping("/commands/categories")
@AllArgsConstructor
public class CategoryCommandController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createCategory(@RequestBody CreateCategoryRequestDTO request) {
        return commandGateway.send(new CreateCategoryCommand(
                UUID.randomUUID().toString(), request.getName(), request.getDescription()));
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
