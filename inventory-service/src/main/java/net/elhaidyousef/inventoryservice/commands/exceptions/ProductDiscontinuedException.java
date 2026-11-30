package net.elhaidyousef.inventoryservice.commands.exceptions;

/**
 *
 * @author Yousef ELHAID
 */
public class ProductDiscontinuedException extends RuntimeException {
    public ProductDiscontinuedException(String message) {
        super(message);
    }
}
