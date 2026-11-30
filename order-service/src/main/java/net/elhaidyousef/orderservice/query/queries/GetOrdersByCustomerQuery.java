package net.elhaidyousef.orderservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
@AllArgsConstructor
public class GetOrdersByCustomerQuery {
    private String customerId;
}
