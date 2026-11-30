package net.elhaidyousef.inventoryservice.query.repositories;

import net.elhaidyousef.inventoryservice.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
public interface ProductRepository extends JpaRepository<Product, String> {
    List<Product> findByCategoryId(String categoryId);
}
