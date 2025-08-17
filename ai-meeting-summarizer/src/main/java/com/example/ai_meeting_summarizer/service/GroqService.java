package com.example.ai_meeting_summarizer.service;


import org.springframework.stereotype.Service;

@Service
public class GroqService {
    public String getSummary(String transcript, String instruction) {
        // Mock AI summary
        return "AI Summary: " + transcript + " | Instruction: " + instruction;
    }
}
