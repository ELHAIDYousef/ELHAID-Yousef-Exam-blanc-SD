package net.elhaidyousef.orderservice.handlers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.orderservice.events.OrderActivatedEvent;
import net.elhaidyousef.orderservice.feign.ProductRestClient;
import org.axonframework.eventhandling.DisallowReplay;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 *
 * @author Yousef ELHAID
 */
@Component
@AllArgsConstructor
public class StockUpdateHandler {
    private final ProductRestClient productRestClient;

    @EventHandler
    @DisallowReplay
    public void on(OrderActivatedEvent event) {
        event.getProductQuantities().forEach((productId, quantity) ->
                productRestClient.removeStock(productId, Map.of("quantity", quantity)));
    }
}
