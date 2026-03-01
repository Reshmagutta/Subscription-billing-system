package com.reshma.subscription.scheduler;

import com.reshma.subscription.entity.Subscription;
import com.reshma.subscription.entity.SubscriptionStatus;
import com.reshma.subscription.repository.SubscriptionRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class SubscriptionScheduler {

    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionScheduler(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    // Runs every day at midnight
    //@Scheduled(cron = "0 0 0 * * ?")
    @Scheduled(fixedRate = 10000)
    public void expireSubscriptions() {

        List<Subscription> activeSubscriptions =
                subscriptionRepository.findByStatus(SubscriptionStatus.ACTIVE);

        for (Subscription subscription : activeSubscriptions) {

            if (subscription.getEndDate().isBefore(LocalDate.now())) {

                subscription.setStatus(SubscriptionStatus.EXPIRED);
                subscriptionRepository.save(subscription);

                System.out.println("Subscription expired: ID " + subscription.getId());
            }
        }
    }
}