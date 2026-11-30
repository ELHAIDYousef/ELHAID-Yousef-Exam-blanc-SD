package net.elhaidyousef.orderservice.feign;

import net.elhaidyousef.orderservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 *
 * @author Yousef ELHAID
 */
@FeignClient(name = "customer-service", url = "${customer.service.url}")
public interface CustomerRestClient {
    @GetMapping("/query/customers/{id}")
    Customer findCustomerById(@PathVariable("id") String id);
}
