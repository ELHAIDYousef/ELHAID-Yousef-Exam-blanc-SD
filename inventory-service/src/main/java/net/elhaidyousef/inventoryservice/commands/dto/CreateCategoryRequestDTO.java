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
public class CreateCategoryRequestDTO {
    private String name;
    private String description;
}
