package com.lethalaric.sample.order_service.item_order.internal.core;

import com.lethalaric.sample.order_service.item_order.internal.model.ItemOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemOrderJpaRepository extends JpaRepository<ItemOrderEntity, Integer> {
}
