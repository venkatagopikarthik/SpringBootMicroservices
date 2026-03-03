package com.inventoryservice.InventoryService.repository;

import com.inventoryservice.InventoryService.model.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryItem,Long> {


    //find an item by its sku code and check quantity is grater than 0
    Optional<InventoryItem> findBySkuCodeAndQuantityGreaterThanZero(String skuCode,int minimumQuantity);

    Optional<InventoryItem> findBySkuCode(String skuCode);
}
