package com.lethalaric.sample.order_service.item_order.internal.model;

import org.springframework.http.HttpStatus;

public record ItemOrderResponse(
        Status status,
        Data data

) {
    public static ItemOrderResponse buildAcceptedResponse(
            String orderId,
            String productName,
            int quantity,
            double price
    ) {
        return new ItemOrderResponse(
                new Status(
                        HttpStatus.ACCEPTED.getReasonPhrase(),
                        "Order is recorded",
                        HttpStatus.ACCEPTED.value()
                ),
                new Data(
                        orderId,
                        productName,
                        quantity,
                        price
                )
        );
    }
}

record Status(
        String status,
        String description,
        int code
) {
}

record Data(
        String orderId,
        String productName,
        int quantity,
        double price
) {
}