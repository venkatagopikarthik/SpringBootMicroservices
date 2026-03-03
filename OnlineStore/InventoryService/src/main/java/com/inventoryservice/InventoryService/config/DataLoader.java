package com.inventoryservice.InventoryService.config;

import com.inventoryservice.InventoryService.model.InventoryItem;
import com.inventoryservice.InventoryService.repository.InventoryRepository;
import com.inventoryservice.InventoryService.service.InventoryService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor

public class DataLoader implements CommandLineRunner {
    private final InventoryRepository inventoryRepository;
    public void run(String... args) throws Exception{

        //Add some products to inventory startup
        inventoryRepository.saveAll(List.of(
//                InventoryItem.builder()
//                                .skuCode("IPHONE-15-BLACK")
//                                        .quantity(10)
//                                                .build(),
//                InventoryItem.builder()
//                        .skuCode ("MACBOOK-PRO-M#")
//                        .quantity(10)
//                        .build(),
//                InventoryItem.builder()
//                        . skuCode("AIRPODS-PRO")
//                        .quantity(100)
//                        .build(),
//                InventoryItem.builder()
//                        .skuCode("IPAD-AIR-WIFI")
//                                        .quantity(0)
//                                        .build()
                new InventoryItem("IPHONE-15-BLACK",10),
                new InventoryItem("IPAD-AIR-WIFI",6)
        ));
        log.info("Inventory data loaded -  products ready");
    }
}
