package net.elhaidyousef.analyticsservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 *
 * @author Yousef ELHAID
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderStats {
    private long count;
    private double total;
    private Date start;
    private Date end;
}
