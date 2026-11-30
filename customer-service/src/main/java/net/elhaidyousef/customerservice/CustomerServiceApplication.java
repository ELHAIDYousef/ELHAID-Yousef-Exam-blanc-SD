package net.elhaidyousef.customerservice;

import org.springframework.boot.SpringApplication;
import net.elhaidyousef.customerservice.config.CustomerConfigParams;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 *
 * @author Yousef ELHAID
 */
@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

}
