package net.elhaidyousef.orderservice.commands.exceptions;

/**
 *
 * @author Yousef ELHAID
 */
public class OrderNotEditableException extends RuntimeException {
    public OrderNotEditableException(String message) {
        super(message);
    }
}
