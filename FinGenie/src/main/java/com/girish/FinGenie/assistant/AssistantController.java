package com.girish.FinGenie.assistant;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/assistant")
public class AssistantController {

    private final AssistantService assistantService;

    public AssistantController(AssistantService assistantService) {
        this.assistantService = assistantService;
    }

    @PostMapping("/ask")
    public Map<String, String> ask(@RequestBody AssistantRequest request) {
        String answer = assistantService.answerQuestion(request.getQuestion());
        return Map.of("answer", answer);
    }
}