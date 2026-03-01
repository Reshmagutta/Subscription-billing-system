package com.reshma.subscription.controller;

import com.reshma.subscription.entity.Subscription;
import com.reshma.subscription.service.SubscriptionService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping
    public Subscription createSubscription(@RequestParam Long userId,
                                           @RequestParam Long planId) {

        return subscriptionService.createSubscription(userId, planId);
    }
    
    @GetMapping("/user/{userId}")
    public List<Subscription> getSubscriptionsByUser(@PathVariable Long userId) {
        return subscriptionService.getSubscriptionsByUser(userId);
    }
}