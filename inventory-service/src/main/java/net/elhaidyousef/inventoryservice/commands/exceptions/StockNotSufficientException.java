package net.elhaidyousef.inventoryservice.commands.exceptions;

/**
 *
 * @author Yousef ELHAID
 */
public class StockNotSufficientException extends RuntimeException {
    public StockNotSufficientException(String message) {
        super(message);
    }
}
