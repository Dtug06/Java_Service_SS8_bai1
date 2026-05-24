package org.example.bai1.service;

import org.example.bai1.DTO.InventorySummary;

public interface InventoryService {
    void stockIn(String sku, Integer quantity, String username, String role);
    void stockOut(String sku, Integer quantity, String username, String role);
    InventorySummary inspectInventory(String username, String role);
    void deleteProduct(Long id, String username, String role);
}
