package com.lethalaric.sample.order_service.item_order.internal.service;

import com.lethalaric.sample.order_service.item_order.internal.core.ItemOrderJpaRepository;
import com.lethalaric.sample.order_service.item_order.internal.core.ItemOrderRepository;
import com.lethalaric.sample.order_service.item_order.internal.mapper.ItemOrderMapper;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrder;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ItemOrderAdapter implements ItemOrderRepository {
    private final ItemOrderJpaRepository itemOrderJpaRepository;

    @Override
    public ItemOrder saveOrder(ItemOrder itemOrder) {
        log.info("Saving item order: {}", itemOrder);
        ItemOrderEntity itemOrderEntity = ItemOrderMapper.toItemOrderEntity(itemOrder);
        ItemOrderEntity savedItemOrderEntity = itemOrderJpaRepository.save(itemOrderEntity);

        log.info("Saved item order: {}", savedItemOrderEntity);
        return ItemOrderMapper.toItemOrder(savedItemOrderEntity);
    }
}
