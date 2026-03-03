package com.inventoryservice.InventoryService.service;

import com.inventoryservice.InventoryService.model.InventoryItem;
import com.inventoryservice.InventoryService.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    /*
    check if the item is in stock
    if yes reserve it by reducing the quantity
     */
    public boolean checkAndReserve(String skuCode,int requestedQuantity){
        log.info("Checking inventory for SKU: {} | Quantity REsquested : {}",skuCode,requestedQuantity);
        Optional<InventoryItem> itemOptional=inventoryRepository.findBySkuCode(skuCode);
        if(itemOptional.isEmpty()){
            log.warn("SKU Not Found in Inventory :{}",skuCode);
            return false;

        }
        InventoryItem item=itemOptional.get();
        if(item.getQuantity()<requestedQuantity){
            log.warn("Insufficient Quantity for SKU: {} | Available : {} | requested : {}",skuCode,item.getQuantity(),requestedQuantity);
            return false;

        }
        //Reserve the stock - reduce the quantity
        item.setQuantity(item.getQuantity()-requestedQuantity);
        inventoryRepository.save(item);
        log.info("Reserved : {} units of {}. Remaining Stock : {}",requestedQuantity,skuCode,item.getQuantity());
        return true;
    }

}
