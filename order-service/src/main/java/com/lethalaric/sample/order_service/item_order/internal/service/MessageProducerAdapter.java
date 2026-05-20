package com.lethalaric.sample.order_service.item_order.internal.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.lethalaric.sample.order_service.item_order.internal.core.MessageProducerService;
import com.lethalaric.sample.order_service.item_order.internal.mapper.MessageMapper;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrder;
import com.lethalaric.sample.order_service.item_order.shared.OrderMessage;
import com.lethalaric.sample.order_service.notification.shared.MessageConstant;
import com.lethalaric.sample.order_service.shared.OrderServiceConstant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MessageProducerAdapter implements MessageProducerService {
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Override
    @Async
    public void publish(String customerEmail, String customerName, ItemOrder itemOrder) {
        log.info("Publishing item order: {}", itemOrder);
        OrderMessage message = MessageMapper.toMessage(customerEmail, customerName, itemOrder);

        log.info("Created order message: {}", message);
        try {
            String jsonMessage = OrderServiceConstant.OBJECT_MAPPER.writeValueAsString(message);
            log.info("order jsonmessage: {}", jsonMessage);
            kafkaTemplate.send(MessageConstant.TOPIC, itemOrder.orderId(), jsonMessage);
        } catch (JsonProcessingException e) {
            log.error("ERROR: failed converting object to json: {}", message, e);
        }
    }
}
