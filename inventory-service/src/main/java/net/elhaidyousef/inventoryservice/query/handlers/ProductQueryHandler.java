package net.elhaidyousef.inventoryservice.query.handlers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.inventoryservice.query.entities.Product;
import net.elhaidyousef.inventoryservice.query.queries.*;
import net.elhaidyousef.inventoryservice.query.repositories.ProductRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
@Service
@AllArgsConstructor
public class ProductQueryHandler {
    private final ProductRepository productRepository;

    @QueryHandler
    public List<Product> on(GetAllProductsQuery query) {
        return productRepository.findAll();
    }

    @QueryHandler
    public Product on(GetProductByIdQuery query) {
        return productRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @QueryHandler
    public List<Product> on(GetProductsByCategoryQuery query) {
        return productRepository.findByCategoryId(query.getCategoryId());
    }
}
