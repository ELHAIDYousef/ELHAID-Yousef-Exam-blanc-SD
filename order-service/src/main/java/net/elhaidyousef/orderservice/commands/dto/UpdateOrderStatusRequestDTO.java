package net.elhaidyousef.orderservice.commands.dto;

import net.elhaidyousef.orderservice.enums.OrderStatus;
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
public class UpdateOrderStatusRequestDTO {
    private OrderStatus status;
}
