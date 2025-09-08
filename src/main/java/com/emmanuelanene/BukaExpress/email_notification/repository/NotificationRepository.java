package com.emmanuelanene.BukaExpress.email_notification.repository;

import com.emmanuelanene.BukaExpress.email_notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
