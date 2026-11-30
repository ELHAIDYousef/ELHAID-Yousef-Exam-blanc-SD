package net.elhaidyousef.inventoryservice.query.repositories;

import net.elhaidyousef.inventoryservice.query.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Yousef ELHAID
 */
public interface CategoryRepository extends JpaRepository<Category, String> {
}
