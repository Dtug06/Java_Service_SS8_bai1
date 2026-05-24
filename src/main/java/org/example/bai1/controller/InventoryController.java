package org.example.bai1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.bai1.DTO.InventorySummary;
import org.example.bai1.DTO.StockRequest;
import org.example.bai1.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request) {

        inventoryService.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Stock In successful");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request) {

        inventoryService.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Stock Out successful");
    }

    @GetMapping("/inspect")
    public ResponseEntity<InventorySummary> inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        return ResponseEntity.ok(inventoryService.inspectInventory(username, role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        inventoryService.deleteProduct(id, username, role);
        return ResponseEntity.ok("Product deleted successfully");
    }
}
