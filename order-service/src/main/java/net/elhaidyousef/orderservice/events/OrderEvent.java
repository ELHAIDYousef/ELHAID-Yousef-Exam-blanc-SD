package net.elhaidyousef.orderservice.events;

import java.util.Date;

/**
 *
 * @author Yousef ELHAID
 */
public record OrderEvent(String orderId, String customerId, double total, Date date) {
}
