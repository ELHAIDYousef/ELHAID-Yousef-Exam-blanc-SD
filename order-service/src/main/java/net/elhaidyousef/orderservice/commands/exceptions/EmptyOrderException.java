package net.elhaidyousef.orderservice.commands.exceptions;

/**
 *
 * @author Yousef ELHAID
 */
public class EmptyOrderException extends RuntimeException {
    public EmptyOrderException(String message) {
        super(message);
    }
}
