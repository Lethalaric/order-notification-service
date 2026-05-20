package com.lethalaric.sample.order_service.item_order.internal.core;

import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrder;

public interface ItemOrderRepository {
    default ItemOrder saveOrder(ItemOrder itemOrder) {
        return null;
    }
}
