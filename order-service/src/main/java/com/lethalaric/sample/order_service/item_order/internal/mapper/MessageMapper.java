package com.lethalaric.sample.order_service.item_order.internal.mapper;

import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrder;
import com.lethalaric.sample.order_service.item_order.shared.OrderMessage;

public class MessageMapper {

    private MessageMapper() {}

    public static OrderMessage toMessage(
            String customerEmail,
            String customerName,
            ItemOrder itemOrder
    ) {
        return OrderMessage.buildCreatedMessage(
                customerEmail,
                customerName,
                itemOrder.orderId(),
                itemOrder.productName(),
                itemOrder.quantity(),
                itemOrder.price()
        );
    }
}
