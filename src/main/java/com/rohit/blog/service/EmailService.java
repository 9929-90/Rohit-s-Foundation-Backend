package com.rohit.blog.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;
    @Value("${spring.mail.username}")
    private String fromEmail;
    @Value("${app.base.url}")
    private String baseUrl;
    public void sendSubscriptionConfirmation(String toEmail, String
            verificationToken) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Confirm Your Subscription");
        message.setText("Thank you for subscribing to our blog!\n\n" +
                "Please click the link below to confirm your subscription:\n" +
                baseUrl + "/api/subscribe/verify?token=" + verificationToken +
                "\n\n" +
                "If you didn't subscribe, please ignore this email.");
        mailSender.send(message);
    }
    public void sendWelcomeEmail(String toEmail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Welcome to Our Blog!");
        message.setText("Welcome to our blog community!\n\n" + "Your subscription has been confirmed. You'll now receive notifications about new blog posts.\n\n" +
        "Thank you for joining us!");
        mailSender.send(message);
    }
    public void sendFeedbackConfirmation(String toEmail, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Feedback Received - Thank You!");
        message.setText("Dear " + name + ",\n\n" +
                        "Thank you for your feedback! We have received your message and will review it shortly.\n\n" +
                "We appreciate you taking the time to reach out to us.\n\n" +
                        "Best regards,\nThe Blog Team");
        mailSender.send(message);
    }
    public void sendFeedbackResponse(String toEmail, String name, String
            response) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Response to Your Feedback");
        message.setText("Dear " + name + ",\n\n" +
                "Thank you for your feedback. Here's our response:\n\n" +
                response + "\n\n" +
                "Best regards,\nThe Blog Team");
        mailSender.send(message);
    }
}