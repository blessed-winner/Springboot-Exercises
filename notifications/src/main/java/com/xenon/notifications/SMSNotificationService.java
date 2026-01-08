package com.xenon.notifications;

public class SMSNotificationService implements NotificationService {
     @Override
     public void send(String message){
        System.out.println("\nSending SMS: " + message);
     };
}