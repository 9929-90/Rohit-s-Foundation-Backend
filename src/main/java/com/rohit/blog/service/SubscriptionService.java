package com.rohit.blog.service;

import com.rohit.blog.dto.SubscribeRequest;
import com.rohit.blog.entity.Subscriber;
import com.rohit.blog.repository.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.UUID;
@Service
public class SubscriptionService {
    @Autowired
    private SubscriberRepository subscriberRepository;
    @Autowired
    private EmailService emailService;
    public String subscribe(SubscribeRequest request) {
        if (subscriberRepository.existsByEmail(request.getEmail())) {
            return "Email already subscribed";
        }
        Subscriber subscriber = new Subscriber();
        subscriber.setEmail(request.getEmail());
        subscriber.setVerificationToken(UUID.randomUUID().toString());
        subscriber.setIsActive(true);
        subscriber.setIsVerified(false);
        subscriberRepository.save(subscriber);
        emailService.sendSubscriptionConfirmation(subscriber.getEmail(),
                subscriber.getVerificationToken());
        return "Subscription successful! Please check your email to verify.";
    }
    public String verifySubscription(String token) {
        Subscriber subscriber =
                subscriberRepository.findByVerificationToken(token)
                        .orElseThrow(() -> new RuntimeException("Invalid verification token"));
        if (subscriber.getIsVerified()) {
            return "Email already verified";
        }
        subscriber.setIsVerified(true);
        subscriber.setVerificationToken(null);
        subscriberRepository.save(subscriber);
        emailService.sendWelcomeEmail(subscriber.getEmail());
        return "Email verified successfully! Welcome to our blog community.";
    }
    public String unsubscribe(String email) {
        Subscriber subscriber = subscriberRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not found"));
        subscriber.setIsActive(false);
        subscriberRepository.save(subscriber);
        return "Unsubscribed successfully";
    }
    public Long getTotalActiveSubscribers() {
        return subscriberRepository.countActiveSubscribers();
    }
}