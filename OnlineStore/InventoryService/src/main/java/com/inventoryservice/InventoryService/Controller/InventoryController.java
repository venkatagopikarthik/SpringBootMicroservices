package com.inventoryservice.InventoryService.Controller;

import com.inventoryservice.InventoryService.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
@Slf4j
public class InventoryController {
    private final InventoryService inventoryService;
    /*
    order service calls this endpoint
    return true if item is in stock and has been reserved
    returns false if out of stock

    Example: GET/api/v1/inventory/check?skuCode=IPHONE-15-BLACK&quantity=1
     */
    @GetMapping("/check")
    public ResponseEntity<Boolean> checkInventory(
            @RequestParam String skuCode,
            @RequestParam int quanity
    ){
        log.info("Inventory Check Request - SKU: {} | QTY: {}",skuCode,quanity);
        boolean isAvailable=inventoryService.checkAndReserve(skuCode,quanity);
        return ResponseEntity.ok(isAvailable);

    }
}
