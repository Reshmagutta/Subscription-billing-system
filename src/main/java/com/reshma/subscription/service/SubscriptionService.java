package com.reshma.subscription.service;

import com.reshma.subscription.entity.*;
import com.reshma.subscription.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final PlanRepository planRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository,
                               UserRepository userRepository,
                               PlanRepository planRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
        this.planRepository = planRepository;
    }

    public Subscription createSubscription(Long userId, Long planId) {

    	Optional<Subscription> existingSubscription =
    	        subscriptionRepository.findByUserIdAndStatus(userId, SubscriptionStatus.ACTIVE);

    	if (existingSubscription.isPresent()) {
    	    throw new RuntimeException("User already has an active subscription");
    	}
    	
        // 1️⃣ Fetch User
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2️⃣ Fetch Plan
        Plan plan = planRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        // 3️⃣ Calculate dates
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(plan.getDurationInDays());

        // 4️⃣ Create Subscription
        Subscription subscription = Subscription.builder()
                .user(user)
                .plan(plan)
                .startDate(startDate)
                .endDate(endDate)
                .status(SubscriptionStatus.ACTIVE)
                .build();

        return subscriptionRepository.save(subscription);
    }
    
    public List<Subscription> getSubscriptionsByUser(Long userId) {

        // optional validation
        userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return subscriptionRepository.findByUserId(userId);
    }
}