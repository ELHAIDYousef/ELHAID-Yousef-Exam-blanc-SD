package net.elhaidyousef.inventoryservice.commands.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Yousef ELHAID
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductRequestDTO {
    private String name;
    private double price;
    private int stockQuantity;
    private String categoryId;
}
