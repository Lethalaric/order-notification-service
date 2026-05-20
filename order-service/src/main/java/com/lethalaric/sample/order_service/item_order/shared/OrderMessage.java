package com.lethalaric.sample.order_service.item_order.shared;

enum OrderEnum {
    CREATED,
    UPDATED,
    CANCELLED
}

public record OrderMessage(
        String customerEmail,
        String customerName,
        OrderEnum status,
        Data orderData
) {
    public static OrderMessage buildCreatedMessage(
            String customerEmail,
            String customerName,
            String orderId,
            String productName,
            int quantity,
            double price
    ) {
        return new OrderMessage(
                customerEmail,
                customerName,
                OrderEnum.CREATED,
                new Data(
                        orderId,
                        productName,
                        quantity,
                        price
                )
        );
    }
}

record Data(
        String orderId,
        String productName,
        int quantity,
        double price
) {
}
