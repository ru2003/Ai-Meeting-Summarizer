package com.example.ai_meeting_summarizer.controller;

import com.example.ai_meeting_summarizer.dto.SummarizeRequest;
import com.example.ai_meeting_summarizer.service.GroqService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/summarizer")
public class SummarizerController {

    private final GroqService groqService;

    public SummarizerController(GroqService groqService) {
        this.groqService = groqService;
    }

    @PostMapping("/generate")
    public ResponseEntity<?> generateSummary(
            @Valid @RequestBody SummarizeRequest request,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(bindingResult.getAllErrors());
        }

        try {
            String summary = groqService.getSummary(
                    request.getText(),
                    request.getInstruction()
            );
            return ResponseEntity.ok(summary);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Summarization failed: " + e.getMessage());
        }
    }
}