package com.example.order_processing_system.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.example.order_processing_system.service.OrderService;

@Component
public class OrderProcessingScheduler {

    private static final Logger logger = LoggerFactory.getLogger(OrderProcessingScheduler.class);

    private final OrderService orderService;

    @Value("${order.scheduler.pending-to-processing-interval-ms:300000}")
    private long intervalMs;

    public OrderProcessingScheduler(OrderService orderService) {
        this.orderService = orderService;
    }

    // run every 5 minutes by default
    @Scheduled(fixedRateString = "${order.scheduler.pending-to-processing-interval-ms:300000}")
    public void runPendingToProcessing() {
        int promoted = orderService.promotePendingToProcessing();
        if (promoted > 0) {
            logger.info("Promoted {} pending orders to processing", promoted);
        } else {
            logger.debug("No pending orders to promote");
        }
    }
}
