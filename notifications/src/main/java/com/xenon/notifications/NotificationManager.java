package com.xenon.notifications;

public class NotificationManager {
    NotificationService notificationService;

    public NotificationManager(NotificationService notificationService){
       this.notificationService = notificationService;
    }

    public void sendNotification(){
        notificationService.send("Hello there, this is the message");
    }
}
