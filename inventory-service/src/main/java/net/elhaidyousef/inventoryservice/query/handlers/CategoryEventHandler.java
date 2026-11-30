package net.elhaidyousef.inventoryservice.query.handlers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.inventoryservice.events.CategoryCreatedEvent;
import net.elhaidyousef.inventoryservice.query.entities.Category;
import net.elhaidyousef.inventoryservice.query.repositories.CategoryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

/**
 *
 * @author Yousef ELHAID
 */
@Service
@AllArgsConstructor
public class CategoryEventHandler {
    private final CategoryRepository categoryRepository;

    @EventHandler
    public void on(CategoryCreatedEvent event) {
        categoryRepository.save(Category.builder()
                .id(event.getId())
                .name(event.getName())
                .description(event.getDescription())
                .build());
    }
}
