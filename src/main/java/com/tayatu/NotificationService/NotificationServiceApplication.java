package com.tayatu.NotificationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NotificationServiceApplication implements CommandLineRunner {

	@Autowired
	private  NotificationSender notificationSender;
	public static void main(String[] args) {
		SpringApplication.run(NotificationServiceApplication.class, args);
	}

	@Override
	public void run(String... args) {
		for(int i=0;i<1;i++) {
			System.out.println("Sending notification number "+i);
			notificationSender.sendNotification("Hello User! This is notification number "+i);
		}

	}

}
