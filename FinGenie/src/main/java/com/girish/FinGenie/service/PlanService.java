package com.girish.FinGenie.service;

import com.girish.FinGenie.model.Plan;
import org.springframework.stereotype.Service;
import com.girish.FinGenie.model.ValidationResult;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlanService {

    public ValidationResult validatePlan(Long planId) {
        List<String> errors = new ArrayList<>();

        Plan plan = plans.stream()
                .filter(p -> p.getPlanId().equals(planId))
                .findFirst()
                .orElse(null);

        if (plan == null) {
            errors.add("Plan not found");
            return new ValidationResult(planId, false, errors);
        }

        if (plan.getBusinessUnit() == null || plan.getBusinessUnit().isBlank()) {
            errors.add("Business unit is required");
        }

        if (plan.getCycle() == null ||
                !(plan.getCycle().equalsIgnoreCase("OP1")
                        || plan.getCycle().equalsIgnoreCase("OP2")
                        || plan.getCycle().equalsIgnoreCase("Forecast"))) {
            errors.add("Cycle must be OP1, OP2, or Forecast");
        }

        if (plan.getCostType() == null ||
                !(plan.getCostType().equalsIgnoreCase("CAPEX")
                        || plan.getCostType().equalsIgnoreCase("OPEX"))) {
            errors.add("Cost type must be CAPEX or OPEX");
        }

        if (plan.getAmount() == null || plan.getAmount() <= 0) {
            errors.add("Amount must be greater than zero");
        }

        return new ValidationResult(planId, errors.isEmpty(), errors);
    }

    private final List<Plan> plans = new ArrayList<>();

    public Plan savePlan(Plan plan) {
        plans.add(plan);
        return plan;
    }

    public List<Plan> getAllPlans() {
        return plans;
    }
}