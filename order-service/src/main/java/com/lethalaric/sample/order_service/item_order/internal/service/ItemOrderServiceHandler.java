package com.lethalaric.sample.order_service.item_order.internal.service;

import com.lethalaric.sample.order_service.item_order.internal.core.ItemOrderRepository;
import com.lethalaric.sample.order_service.item_order.internal.core.ItemOrderService;
import com.lethalaric.sample.order_service.item_order.internal.core.MessageProducerService;
import com.lethalaric.sample.order_service.item_order.internal.mapper.ItemOrderMapper;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrder;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderRequest;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemOrderServiceHandler implements ItemOrderService {
    private final ItemOrderRepository itemOrderRepository;
    private final MessageProducerService messageProducerService;

    @Override
    public ItemOrderResponse executeOrder(ItemOrderRequest itemOrderRequest) {
        log.info("Order request: {}", itemOrderRequest);
        ItemOrder itemOrder = ItemOrderMapper.toItemOrder(itemOrderRequest);

        ItemOrder savedItemOrder = itemOrderRepository.saveOrder(itemOrder);

        messageProducerService.publish(itemOrderRequest.customerEmail(), itemOrderRequest.customerName(), savedItemOrder);

        return ItemOrderMapper.toItemOrderResponse(savedItemOrder);
    }
}
