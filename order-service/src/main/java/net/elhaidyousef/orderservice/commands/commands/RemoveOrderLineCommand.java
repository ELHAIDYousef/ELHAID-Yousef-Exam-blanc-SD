package net.elhaidyousef.orderservice.commands.commands;

import lombok.Getter;

/**
 *
 * @author Yousef ELHAID
 */
@Getter
public class RemoveOrderLineCommand extends BaseCommand<String> {
    private String lineId;

    public RemoveOrderLineCommand(String id, String lineId) {
        super(id);
        this.lineId = lineId;
    }
}
