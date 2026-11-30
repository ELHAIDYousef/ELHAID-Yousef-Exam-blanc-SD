package net.elhaidyousef.inventoryservice.commands.dto;

import net.elhaidyousef.inventoryservice.enums.ProductState;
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
public class UpdateProductStateRequestDTO {
    private ProductState state;
}
