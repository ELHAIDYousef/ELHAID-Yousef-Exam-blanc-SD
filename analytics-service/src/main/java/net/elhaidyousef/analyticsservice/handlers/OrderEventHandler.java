package net.elhaidyousef.analyticsservice.handlers;

import net.elhaidyousef.analyticsservice.events.OrderEvent;
import net.elhaidyousef.analyticsservice.model.OrderStats;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.common.utils.Bytes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.Grouped;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.apache.kafka.streams.state.WindowStore;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.support.serializer.JsonSerde;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Date;
import java.util.function.Function;

/**
 *
 * @author Yousef ELHAID
 */
@Component
public class OrderEventHandler {
    public static final String STORE = "order-stats-store";

    @Bean
    public Function<KStream<String, OrderEvent>, KStream<String, OrderStats>> kStreamFunction() {
        return input -> input
                .map((key, value) -> new KeyValue<>("orders", value))
                .groupByKey(Grouped.with(Serdes.String(), new JsonSerde<>(OrderEvent.class)))
                .windowedBy(TimeWindows.ofSizeWithNoGrace(Duration.ofSeconds(5)))
                .aggregate(
                        OrderStats::new,
                        (key, event, stats) -> {
                            stats.setCount(stats.getCount() + 1);
                            stats.setTotal(stats.getTotal() + event.total());
                            return stats;
                        },
                        Materialized.<String, OrderStats, WindowStore<Bytes, byte[]>>as(STORE)
                                .withKeySerde(Serdes.String())
                                .withValueSerde(new JsonSerde<>(OrderStats.class)))
                .toStream()
                .map((window, stats) -> {
                    stats.setStart(new Date(window.window().start()));
                    stats.setEnd(new Date(window.window().end()));
                    return new KeyValue<>(window.key(), stats);
                });
    }
}
