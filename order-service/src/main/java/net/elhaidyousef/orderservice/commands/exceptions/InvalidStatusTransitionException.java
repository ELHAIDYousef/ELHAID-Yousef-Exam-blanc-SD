package net.elhaidyousef.orderservice.commands.exceptions;

/**
 *
 * @author Yousef ELHAID
 */
public class InvalidStatusTransitionException extends RuntimeException {
    public InvalidStatusTransitionException(String message) {
        super(message);
    }
}
