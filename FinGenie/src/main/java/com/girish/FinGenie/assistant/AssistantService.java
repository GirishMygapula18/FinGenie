package com.girish.FinGenie.assistant;

import com.girish.FinGenie.model.ValidationResult;
import com.girish.FinGenie.service.PlanService;
import org.springframework.stereotype.Service;

@Service
public class AssistantService {

    private final PlanService planService;

    public AssistantService(PlanService planService) {
        this.planService = planService;
    }

    public String answerQuestion(String question) {
        Long planId = extractPlanId(question);

        if (planId == null) {
            return "I couldn't find a plan id in the question.";
        }

        ValidationResult result = planService.validatePlan(planId);

        if (result.isValid()) {
            return "Plan " + planId + " passed all validation checks.";
        }

        return "Plan " + planId + " failed validation because " + String.join(", ", result.getErrors()) + ".";
    }

    private Long extractPlanId(String question) {
        String[] words = question.split(" ");

        for (String word : words) {
            try {
                return Long.parseLong(word);
            } catch (NumberFormatException ignored) {
            }
        }

        return null;
    }
}