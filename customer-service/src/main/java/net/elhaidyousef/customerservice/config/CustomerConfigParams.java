package net.elhaidyousef.customerservice.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 *
 * @author Yousef ELHAID
 */
@ConfigurationProperties(prefix = "customer.params")
@Data
public class CustomerConfigParams {
    private int maxNameLength = 100;
}
