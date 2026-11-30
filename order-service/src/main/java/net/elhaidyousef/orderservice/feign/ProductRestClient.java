package net.elhaidyousef.orderservice.feign;

import net.elhaidyousef.orderservice.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 *
 * @author Yousef ELHAID
 */
@FeignClient(name = "inventory-service", url = "${inventory.service.url}")
public interface ProductRestClient {
    @GetMapping("/query/products/{id}")
    Product findProductById(@PathVariable("id") String id);
}
