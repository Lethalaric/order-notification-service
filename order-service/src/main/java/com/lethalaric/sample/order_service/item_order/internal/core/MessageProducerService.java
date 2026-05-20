package com.lethalaric.sample.order_service.item_order.internal.core;

import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrder;

public interface MessageProducerService {
    void publish(String customerEmail, String customerName, ItemOrder itemOrder);
}
