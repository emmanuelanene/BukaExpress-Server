package com.emmanuelanene.BukaExpress.email_notification.services;

import com.emmanuelanene.BukaExpress.email_notification.dtos.NotificationDTO;

public interface NotificationService {
    void sendEmail(NotificationDTO notificationDTO);
}
