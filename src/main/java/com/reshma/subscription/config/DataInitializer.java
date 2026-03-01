package com.reshma.subscription.config;

import com.reshma.subscription.entity.Plan;
import com.reshma.subscription.repository.PlanRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final PlanRepository planRepository;

    public DataInitializer(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    @PostConstruct
    public void loadPlans() {

        if (planRepository.count() == 0) {

            planRepository.save(
                    Plan.builder()
                            .planName("BASIC")
                            .price(199.0)
                            .durationInDays(30)
                            .build()
            );

            planRepository.save(
                    Plan.builder()
                            .planName("PREMIUM")
                            .price(499.0)
                            .durationInDays(30)
                            .build()
            );

            planRepository.save(
                    Plan.builder()
                            .planName("YEARLY")
                            .price(4999.0)
                            .durationInDays(365)
                            .build()
            );

            System.out.println("Default Plans Inserted!");
        }
    }
}