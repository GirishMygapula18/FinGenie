package com.girish.FinGenie.model;

import java.util.List;

public class ValidationResult {

    private Long planId;
    private boolean valid;
    private List<String> errors;

    public ValidationResult(Long planId, boolean valid, List<String> errors) {
        this.planId = planId;
        this.valid = valid;
        this.errors = errors;
    }

    public Long getPlanId() {
        return planId;
    }

    public boolean isValid() {
        return valid;
    }

    public List<String> getErrors() {
        return errors;
    }
}