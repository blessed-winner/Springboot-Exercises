package com.xenon.notifications;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationManager {
    NotificationService notificationService;

    public NotificationManager(@Qualifier("SMS") NotificationService notificationService){
       this.notificationService = notificationService;
    }

    public void sendNotification(){
        notificationService.send("Hello there, this is the message");
    }
}
