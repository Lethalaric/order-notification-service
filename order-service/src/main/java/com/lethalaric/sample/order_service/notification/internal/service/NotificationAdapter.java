package com.lethalaric.sample.order_service.notification.internal.service;

import com.lethalaric.sample.order_service.notification.internal.core.NotificationJpaRepository;
import com.lethalaric.sample.order_service.notification.internal.core.NotificationService;
import com.lethalaric.sample.order_service.notification.internal.mapper.NotificationMapper;
import com.lethalaric.sample.order_service.notification.internal.model.Notification;
import com.lethalaric.sample.order_service.notification.internal.model.NotificationConstant;
import com.lethalaric.sample.order_service.notification.internal.model.NotificationEntity;
import com.lethalaric.sample.order_service.notification.shared.MessageEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationAdapter implements NotificationService {
    private final NotificationJpaRepository notificationJpaRepository;
    private final TaskScheduler taskScheduler;

    @Override
    public void processMessage(Notification notification) {
        log.info("process notification message: {}", notification);

        NotificationEntity notificationEntity = NotificationMapper.toNotificationEntity(notification);
        notificationJpaRepository.save(notificationEntity);

        taskScheduler.schedule(
                () -> notificationSent(notificationEntity.getId(), notification),
                Instant.now().plusSeconds(NotificationConstant.SCHEDULER_WAIT_10S));
    }

    private void notificationSent(int notificationId, Notification notification) {
        log.info("notification successfully sent: {}", notification);
        Optional<NotificationEntity> notificationEntityOptional = notificationJpaRepository.findById(notificationId);

        if (notificationEntityOptional.isPresent()) {
            NotificationEntity notificationEntity = notificationEntityOptional.get();
            log.info("updating notification status: {}", notificationEntity);
            notificationEntity.setStatus(MessageEnum.SENT);
            notificationJpaRepository.save(notificationEntity);
        } else {
            log.error("ERROR: notificationId is not found: {}", notificationId);
        }
    }
}
