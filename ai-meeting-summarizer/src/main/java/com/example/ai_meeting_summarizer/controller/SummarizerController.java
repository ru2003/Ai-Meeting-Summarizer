package com.example.ai_meeting_summarizer.controller;



import com.example.ai_meeting_summarizer.dto.SummarizeRequest;
import com.example.ai_meeting_summarizer.service.GroqService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/summarizer")
public class SummarizerController {

    private final GroqService groqService;

    public SummarizerController(GroqService groqService) {
        this.groqService = groqService;
    }

    @PostMapping("/generate")
    public String generateSummary(@RequestBody SummarizeRequest request) {
        return groqService.getSummary(request.getTranscript(), request.getInstruction());
    }
}

