package com.lethalaric.sample.order_service.item_order.internal.controller;

import com.lethalaric.sample.order_service.item_order.internal.core.ItemOrderService;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderRequest;
import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/order")
@RequiredArgsConstructor
public class ItemOrderController {
    private final ItemOrderService itemOrderService;

    @PostMapping
    public ResponseEntity<ItemOrderResponse> executeOrder(@RequestBody ItemOrderRequest itemOrderRequest) {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(itemOrderService.executeOrder(itemOrderRequest));
    }
}
