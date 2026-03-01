package com.reshma.subscription.service;

import com.reshma.subscription.entity.Plan;
import com.reshma.subscription.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlanService {

    private final PlanRepository planRepository;

    public PlanService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    // Create Plan
    public Plan createPlan(Plan plan) {
        return planRepository.save(plan);
    }

    // Get All Plans
    public List<Plan> getAllPlans() {
        return planRepository.findAll();
    }

    // Get Plan By Id
    public Plan getPlanById(Long id) {
        return planRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan not found with id: " + id));
    }

    // Delete Plan
    public void deletePlan(Long id) {
        if (!planRepository.existsById(id)) {
            throw new RuntimeException("Plan not found with id: " + id);
        }
        planRepository.deleteById(id);
    }
}