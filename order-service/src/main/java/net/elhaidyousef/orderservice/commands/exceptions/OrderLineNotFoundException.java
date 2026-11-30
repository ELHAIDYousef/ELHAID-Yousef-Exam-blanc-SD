package net.elhaidyousef.orderservice.commands.exceptions;

/**
 *
 * @author Yousef ELHAID
 */
public class OrderLineNotFoundException extends RuntimeException {
    public OrderLineNotFoundException(String message) {
        super(message);
    }
}
