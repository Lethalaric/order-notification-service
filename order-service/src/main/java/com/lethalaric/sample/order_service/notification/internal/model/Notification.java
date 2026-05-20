package com.lethalaric.sample.order_service.notification.internal.model;

import com.lethalaric.sample.order_service.notification.shared.MessageEnum;

public record Notification(
        String customerEmail,
        String customerName,
        String jsonMessage,
        MessageEnum status
) {
}
