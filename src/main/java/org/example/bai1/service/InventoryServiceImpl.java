package org.example.bai1.service;

import lombok.RequiredArgsConstructor;
import org.example.bai1.DTO.InventorySummary;
import org.example.bai1.entiry.Product;
import org.example.bai1.repository.InventoryLogRepository;
import org.example.bai1.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final ProductRepository productRepository;
    private final InventoryLogRepository logRepository;

    @Override
    public void stockIn(String sku, Integer quantity, String username, String role) {
        int updated = productRepository.stockIn(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm với SKU: " + sku);
        }
    }

    @Override
    public void stockOut(String sku, Integer quantity, String username, String role) {
        int updated = productRepository.stockOut(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm hoặc số lượng không đủ với SKU: " + sku);
        }
    }

    @Override
    public InventorySummary inspectInventory(String username, String role) {
        List<Product> products = productRepository.findAll();
        long totalQuantity = products.stream().mapToLong(p -> p.getQuantity()).sum();
        double totalValue = products.stream().mapToDouble(p -> p.getQuantity() * p.getPrice()).sum();

        return new InventorySummary(totalQuantity, totalValue);
    }

    @Override
    public void deleteProduct(Long id, String username, String role) {
        productRepository.deleteById(id);
    }
}
