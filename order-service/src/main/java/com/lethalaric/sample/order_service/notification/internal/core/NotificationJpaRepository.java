package com.lethalaric.sample.order_service.notification.internal.core;

import com.lethalaric.sample.order_service.notification.internal.model.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationJpaRepository extends JpaRepository<NotificationEntity, Integer> {
}
