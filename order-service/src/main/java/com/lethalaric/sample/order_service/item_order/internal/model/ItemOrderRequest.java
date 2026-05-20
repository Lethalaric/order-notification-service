package com.lethalaric.sample.order_service.item_order.internal.model;

public record ItemOrderRequest(
        String customerEmail,
        String customerName,
        String productName,
        int quantity,
        double price
) {
}
