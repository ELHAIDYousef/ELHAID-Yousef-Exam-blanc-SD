package net.elhaidyousef.analyticsservice.controllers;

import lombok.AllArgsConstructor;
import net.elhaidyousef.analyticsservice.handlers.OrderEventHandler;
import net.elhaidyousef.analyticsservice.model.OrderStats;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.state.QueryableStoreTypes;
import org.apache.kafka.streams.state.ReadOnlyWindowStore;
import org.apache.kafka.streams.state.WindowStoreIterator;
import org.springframework.cloud.stream.binder.kafka.streams.InteractiveQueryService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;

/**
 *
 * @author Yousef ELHAID
 */
@RestController
@AllArgsConstructor
public class OrderEventController {
    private final InteractiveQueryService interactiveQueryService;

    @GetMapping(value = "/stats/orders", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<OrderStats> stats() {
        return Flux.interval(Duration.ofSeconds(1)).map(sequence -> currentWindow());
    }

    private OrderStats currentWindow() {
        Instant now = Instant.now();
        OrderStats result = new OrderStats(0, 0, new Date(now.toEpochMilli() - 5000), new Date(now.toEpochMilli()));
        try {
            ReadOnlyWindowStore<String, OrderStats> store = interactiveQueryService
                    .getQueryableStore(OrderEventHandler.STORE, QueryableStoreTypes.<String, OrderStats>windowStore());
            try (WindowStoreIterator<OrderStats> iterator = store.fetch("orders", now.minusSeconds(5), now)) {
                while (iterator.hasNext()) {
                    KeyValue<Long, OrderStats> entry = iterator.next();
                    result = entry.value;
                    result.setStart(new Date(entry.key));
                    result.setEnd(new Date(entry.key + 5000));
                }
            }
        } catch (Exception ignored) {
        }
        return result;
    }
}
