package net.elhaidyousef.orderservice.commands.exceptions;

/**
 *
 * @author Yousef ELHAID
 */
public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(String message) {
        super(message);
    }
}
