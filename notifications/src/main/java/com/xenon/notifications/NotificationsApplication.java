package com.xenon.notifications;

//import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NotificationsApplication {

	public static void main(String[] args) {
		//SpringApplication.run(NotificationsApplication.class, args);
		NotificationManager emailNotification = new NotificationManager(new EmailNotificationService());
		emailNotification.sendNotification();

		NotificationManager SMSNotification = new NotificationManager(new SMSNotificationService());
		SMSNotification.sendNotification();
	}

}
