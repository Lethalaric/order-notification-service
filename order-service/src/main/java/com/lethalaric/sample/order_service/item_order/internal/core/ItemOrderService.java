package com.lethalaric.sample.order_service.item_order.internal.core;

import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderRequest;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderResponse;

public interface ItemOrderService {
    default ItemOrderResponse executeOrder(ItemOrderRequest itemOrderRequest) {
        return null;
    }
}
