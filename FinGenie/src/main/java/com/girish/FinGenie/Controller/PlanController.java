package com.girish.FinGenie.Controller;

import com.girish.FinGenie.model.Plan;
import com.girish.FinGenie.service.PlanService;
import org.springframework.web.bind.annotation.*;
import com.girish.FinGenie.model.ValidationResult;

import java.util.List;

@RestController
@RequestMapping("/plans")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @PostMapping
    public Plan createPlan(@RequestBody Plan plan) {
        System.out.println("Received Plan: " + plan.getPlanId());
        return planService.savePlan(plan);
    }

    @GetMapping
    public List<Plan> getAllPlans() {
        return planService.getAllPlans();
    }

    @PostMapping("/{planId}/validate")
    public ValidationResult validatePlan(@PathVariable Long planId) {
        return planService.validatePlan(planId);
    }
}