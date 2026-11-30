package net.elhaidyousef.orderservice.commands.exceptions;

/**
 *
 * @author Yousef ELHAID
 */
public class StockNotSufficientException extends RuntimeException {
    public StockNotSufficientException(String message) {
        super(message);
    }
}
