package net.elhaidyousef.customerservice.commands.commands;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class CreateCustomerCommand extends BaseCommand<String> {
    private String name;
    private String address;
    private String email;
    private String phone;

    public CreateCustomerCommand(String id, String name, String address, String email, String phone) {
        super(id);
        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;
    }
}
