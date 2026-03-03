package com.orderservice.OrderService.client;

//import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;
import java.time.Duration;
//import java.util.logging.Logger;

import org.springframework.boot.web.client.RestTemplateBuilder;
@Component
//@Slf4j
public class InventoryClient {
Logger log= LoggerFactory.getLogger(InventoryClient.class);
    private final RestTemplate restTemplate;

    @Value("${inventory.service.url}")
    private String inventoryServiceUrl;

    public InventoryClient(RestTemplateBuilder builder) {
        this.restTemplate = builder.setConnectTimeout(Duration.ofSeconds(3))
                .build(); //this returns restTemplate object
    }
//    Returns true if yes and the stock has been reserved.
// Returns false if out of stock

    public boolean checkAndReserve(String skuCode, int quantity) {

        String url = inventoryServiceUrl + "/api/inventory/check/" +
                "?skuCode=" + skuCode + "&quantity=" + quantity;
        log.info("Calling Inventory Service: {}", url);

        try {
            Boolean result = restTemplate.getForObject(url, Boolean.class);
            return Boolean.TRUE.equals(result);
        } catch (Exception e) {
            log.error("Inventory Service called failed: {}", e.getMessage());
            throw new RuntimeException(
                    "Cannot reacg Inventory Service, please try again later");

        }


    }
}
