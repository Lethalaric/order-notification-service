package com.lethalaric.sample.order_service.notification.internal.service;

import com.lethalaric.sample.order_service.item_order.shared.OrderMessage;
import com.lethalaric.sample.order_service.notification.internal.core.NotificationService;
import com.lethalaric.sample.order_service.notification.internal.mapper.NotificationMapper;
import com.lethalaric.sample.order_service.notification.internal.model.Notification;
import com.lethalaric.sample.order_service.notification.shared.MessageConstant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationListenerService {
    private final NotificationService notificationService;

    @KafkaListener(
            topics = MessageConstant.TOPIC
    )
    public void handleItemOrderCreated(OrderMessage orderMessage) {
        log.info("Order is received: {}", orderMessage);

        Notification notification = NotificationMapper.toNotification(orderMessage);
        notificationService.processMessage(notification);
    }
}
