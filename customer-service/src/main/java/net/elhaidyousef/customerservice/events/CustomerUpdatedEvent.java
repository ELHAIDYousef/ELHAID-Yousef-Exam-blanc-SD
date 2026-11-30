package net.elhaidyousef.customerservice.events;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class CustomerUpdatedEvent extends BaseEvent<String> {
    private String name;
    private String address;
    private String email;
    private String phone;

    public CustomerUpdatedEvent(String id, String name, String address, String email, String phone) {
        super(id);
        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;
    }
}
