package net.elhaidyousef.orderservice.handlers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.orderservice.events.OrderActivatedEvent;
import net.elhaidyousef.orderservice.events.OrderEvent;
import org.axonframework.eventhandling.DisallowReplay;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.Timestamp;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Date;

/**
 *
 * @author Yousef ELHAID
 */
@Component
@AllArgsConstructor
public class OrderKafkaHandler {
    private final StreamBridge streamBridge;

    @EventHandler
    @DisallowReplay
    public void on(OrderActivatedEvent event, @Timestamp Instant timestamp) {
        streamBridge.send("orders", new OrderEvent(event.getId(), event.getCustomerId(), event.getTotal(), Date.from(timestamp)));
    }
}
