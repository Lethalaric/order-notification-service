package com.lethalaric.sample.order_service.notification.internal.core;

import com.lethalaric.sample.order_service.notification.internal.model.Notification;

public interface NotificationService {
    void processMessage(Notification notification);
}
