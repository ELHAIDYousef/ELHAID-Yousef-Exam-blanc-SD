package net.elhaidyousef.inventoryservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
@AllArgsConstructor
public class GetProductsByCategoryQuery {
    private String categoryId;
}
