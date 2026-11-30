package net.elhaidyousef.inventoryservice.events;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
public abstract class BaseEvent<T> {
    @Getter
    private T id;

    public BaseEvent(T id) {
        this.id = id;
    }
}
