package net.elhaidyousef.inventoryservice.query.controllers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.inventoryservice.query.entities.Product;
import net.elhaidyousef.inventoryservice.query.queries.*;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 *
 * @author Yousef ELHAID
 */
@RestController
@RequestMapping("/query/products")
@AllArgsConstructor
public class ProductQueryController {
    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Product>> products() {
        return queryGateway.query(new GetAllProductsQuery(), ResponseTypes.multipleInstancesOf(Product.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<Product> productById(@PathVariable String id) {
        return queryGateway.query(new GetProductByIdQuery(id), ResponseTypes.optionalInstanceOf(Product.class))
                .thenApply(result -> result.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found")));
    }

    @GetMapping("/category/{categoryId}")
    public CompletableFuture<List<Product>> productsByCategory(@PathVariable String categoryId) {
        return queryGateway.query(new GetProductsByCategoryQuery(categoryId), ResponseTypes.multipleInstancesOf(Product.class));
    }
}
