package net.elhaidyousef.orderservice.commands.commands;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class ActivateOrderCommand extends BaseCommand<String> {

    public ActivateOrderCommand(String id) {
        super(id);
    }
}
