package org.example.bai1.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.example.bai1.entiry.InventoryLog;
import org.example.bai1.repository.InventoryLogRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository logRepository;

    @AfterReturning("execution(* com.example.service.InventoryService.stockIn(..)) && args(sku, quantity, username, role)")
    public void logStockIn(String sku, Integer quantity, String username, String role) {
        logAction(username, "STOCK_IN", sku, quantity);
    }

    @AfterReturning("execution(* com.example.service.InventoryService.stockOut(..)) && args(sku, quantity, username, role)")
    public void logStockOut(String sku, Integer quantity, String username, String role) {
        logAction(username, "STOCK_OUT", sku, quantity);
    }

    private void logAction(String username, String action, String sku, Integer quantity) {
        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction(action);
        log.setDetail(String.format("[Timestamp] - User: %s performed %s successfully. Quantity changed: %d on SKU: %s",
                username, action, quantity, sku));
        logRepository.save(log);
    }
}
