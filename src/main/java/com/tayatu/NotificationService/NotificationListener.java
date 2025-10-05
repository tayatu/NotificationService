package com.tayatu.NotificationService;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    @Autowired
    private JavaMailSender mailSender;

    @RabbitListener(queues = "notificationQueue")
    public void receiveMessage(String message) {
        // Send email
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo("sarthak.paliwal7@example.com"); // Replace with recipient's email
        mail.setSubject("New Notification");
        mail.setText(message);
        mailSender.send(mail);
    }
}