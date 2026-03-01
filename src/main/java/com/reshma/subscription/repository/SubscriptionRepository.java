package com.reshma.subscription.repository;

import com.reshma.subscription.entity.Subscription;
import com.reshma.subscription.entity.SubscriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    Optional<Subscription> findByUserIdAndStatus(Long userId, SubscriptionStatus status);

    List<Subscription> findByStatus(SubscriptionStatus status);
    
    List<Subscription> findByUserId(Long userId);
}