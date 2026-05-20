package com.lethalaric.sample.order_service.item_order.internal.mapper;

import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrder;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderEntity;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderRequest;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderResponse;
import com.lethalaric.sample.order_service.shared.OrderServiceConstant;

import java.time.LocalDateTime;

public class ItemOrderMapper {
    private static final int ORDER_ID_BOUND = 4;

    private ItemOrderMapper() {}

    public static ItemOrder toItemOrder(ItemOrderRequest itemOrderRequest) {
        return ItemOrder.build(
                itemOrderRequest.productName(),
                itemOrderRequest.quantity(),
                itemOrderRequest.price()
        );
    }

    public static ItemOrder toItemOrder(ItemOrderEntity itemOrderEntity) {
        return ItemOrder.build(
                itemOrderEntity.getOrderId(),
                itemOrderEntity.getProductName(),
                itemOrderEntity.getQuantity(),
                itemOrderEntity.getPrice()
        );
    }

    public static ItemOrderEntity toItemOrderEntity(ItemOrder itemOrder) {
        LocalDateTime now = LocalDateTime.now();
        String nowTimestamp = now.format(OrderServiceConstant.DATE_TIMESTAMP_FORMAT);
        int uniqueCode = OrderServiceConstant.RAND.nextInt(ORDER_ID_BOUND);
        String orderId = String.format("IO%s%s", nowTimestamp, uniqueCode);
        return ItemOrderEntity
                .builder()
                .orderId(orderId)
                .productName(itemOrder.productName())
                .quantity(itemOrder.quantity())
                .price(itemOrder.price())
                .build();
    }

    public static ItemOrderResponse toItemOrderResponse(ItemOrder itemOrder) {
        return ItemOrderResponse.buildAcceptedResponse(
                itemOrder.orderId(),
                itemOrder.productName(),
                itemOrder.quantity(),
                itemOrder.price()
        );
    }
}
