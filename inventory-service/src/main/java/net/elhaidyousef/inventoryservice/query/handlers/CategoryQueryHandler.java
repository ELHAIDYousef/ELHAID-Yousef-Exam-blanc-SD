package net.elhaidyousef.inventoryservice.query.handlers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.inventoryservice.query.entities.Category;
import net.elhaidyousef.inventoryservice.query.queries.GetAllCategoriesQuery;
import net.elhaidyousef.inventoryservice.query.repositories.CategoryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
@Service
@AllArgsConstructor
public class CategoryQueryHandler {
    private final CategoryRepository categoryRepository;

    @QueryHandler
    public List<Category> on(GetAllCategoriesQuery query) {
        return categoryRepository.findAll();
    }
}
