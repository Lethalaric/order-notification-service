package com.lethalaric.sample.order_service.notification.internal.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.lethalaric.sample.order_service.item_order.shared.OrderMessage;
import com.lethalaric.sample.order_service.notification.internal.model.Notification;
import com.lethalaric.sample.order_service.notification.internal.model.NotificationEntity;
import com.lethalaric.sample.order_service.notification.shared.MessageEnum;
import com.lethalaric.sample.order_service.shared.OrderServiceConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
public class NotificationMapper {

    private NotificationMapper() {}

    public static Notification toNotification(OrderMessage orderMessage) {
        Map<String, Object> jsonMessage = null;
        try {
            jsonMessage = OrderServiceConstant.OBJECT_MAPPER.convertValue(orderMessage.orderData(), HashMap.class);
            jsonMessage.put("orderStatus", orderMessage.status());

            return new Notification(
                    orderMessage.customerEmail(),
                    orderMessage.customerName(),
                    OrderServiceConstant.OBJECT_MAPPER.writeValueAsString(jsonMessage),
                    MessageEnum.ONPROGRESS
            );
        } catch (JsonProcessingException e) {
            log.error("ERROR: failed while converting object to json: {}", jsonMessage, e);
        }
        
        return null;
    }

    public static NotificationEntity toNotificationEntity(Notification notification) {
        return NotificationEntity
                .builder()
                .customerEmail(notification.customerEmail())
                .customerName(notification.customerName())
                .status(notification.status())
                .jsonMessage(notification.jsonMessage())
                .build();
    }
}
