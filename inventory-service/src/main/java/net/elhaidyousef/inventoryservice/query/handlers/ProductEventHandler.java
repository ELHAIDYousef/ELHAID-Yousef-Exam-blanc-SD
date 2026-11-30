package net.elhaidyousef.inventoryservice.query.handlers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.inventoryservice.enums.ProductState;
import net.elhaidyousef.inventoryservice.events.*;
import net.elhaidyousef.inventoryservice.query.entities.Product;
import net.elhaidyousef.inventoryservice.query.repositories.CategoryRepository;
import net.elhaidyousef.inventoryservice.query.repositories.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

/**
 *
 * @author Yousef ELHAID
 */
@Service
@AllArgsConstructor
public class ProductEventHandler {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @EventHandler
    public void on(ProductCreatedEvent event) {
        productRepository.save(Product.builder()
                .id(event.getId())
                .name(event.getName())
                .price(event.getPrice())
                .stockQuantity(event.getStockQuantity())
                .state(event.getState())
                .category(categoryRepository.findById(event.getCategoryId()).orElse(null))
                .build());
    }

    @EventHandler
    public void on(ProductPriceUpdatedEvent event) {
        Product product = productRepository.findById(event.getId()).orElseThrow();
        product.setPrice(event.getPrice());
        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductStockAddedEvent event) {
        Product product = productRepository.findById(event.getId()).orElseThrow();
        product.setStockQuantity(product.getStockQuantity() + event.getQuantity());
        if (product.getState() == ProductState.OUT_OF_STOCK) {
            product.setState(ProductState.AVAILABLE);
        }
        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductStockRemovedEvent event) {
        Product product = productRepository.findById(event.getId()).orElseThrow();
        product.setStockQuantity(product.getStockQuantity() - event.getQuantity());
        if (product.getStockQuantity() == 0 && product.getState() == ProductState.AVAILABLE) {
            product.setState(ProductState.OUT_OF_STOCK);
        }
        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductStateUpdatedEvent event) {
        Product product = productRepository.findById(event.getId()).orElseThrow();
        product.setState(event.getState());
        productRepository.save(product);
    }
}
