package net.elhaidyousef.inventoryservice.query.controllers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.inventoryservice.query.entities.Category;
import net.elhaidyousef.inventoryservice.query.queries.GetAllCategoriesQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 *
 * @author Yousef ELHAID
 */
@RestController
@RequestMapping("/query/categories")
@AllArgsConstructor
public class CategoryQueryController {
    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Category>> categories() {
        return queryGateway.query(new GetAllCategoriesQuery(), ResponseTypes.multipleInstancesOf(Category.class));
    }
}
