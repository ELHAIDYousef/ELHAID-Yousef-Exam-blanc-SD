package net.elhaidyousef.orderservice.commands.aggregates;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.EntityId;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
@AllArgsConstructor
public class OrderLineMember {
    @EntityId
    private String lineId;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;
}
