package net.elhaidyousef.orderservice.commands.dto;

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
public class AddOrderLineRequestDTO {
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;
}
