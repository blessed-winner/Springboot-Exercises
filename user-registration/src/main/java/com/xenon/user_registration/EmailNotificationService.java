package com.xenon.user_registration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service("email-notification")
public class EmailNotificationService implements NotificationService {
    @Value("${email.host}")
    private String mailHost;

    @Value("${email.port}")
    private String mailPort;

     @Override
     public void send(String message,String recipientEmail){
         System.out.println("EMAIL: " + message);
         System.out.println("FROM: mail.org" + "==============" + " TO: " + recipientEmail);
         System.out.println("HOST: " + mailHost);
         System.out.println("PORT: " + mailPort);
     }
}
