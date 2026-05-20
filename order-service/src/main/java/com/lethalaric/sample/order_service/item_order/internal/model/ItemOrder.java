package com.lethalaric.sample.order_service.item_order.internal.model;

public record ItemOrder(
        String orderId,
        String productName,
        int quantity,
        double price
) {
    public static ItemOrder build(
            String productName,
            int quantity,
            double price
    ) {
        return new ItemOrder(
                null,
                productName,
                quantity,
                price
        );
    }

    public static ItemOrder build(
            String orderId,
            String productName,
            int quantity,
            double price
    ) {
        return new ItemOrder(
                orderId,
                productName,
                quantity,
                price
        );
    }
}
