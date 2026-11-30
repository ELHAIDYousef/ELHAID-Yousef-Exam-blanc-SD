package net.elhaidyousef.orderservice.events;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class OrderLineRemovedEvent extends BaseEvent<String> {
    private String lineId;

    public OrderLineRemovedEvent(String id, String lineId) {
        super(id);
        this.lineId = lineId;
    }
}
