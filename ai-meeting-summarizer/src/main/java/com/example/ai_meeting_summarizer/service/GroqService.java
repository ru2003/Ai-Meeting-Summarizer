package com.example.ai_meeting_summarizer.service;

import com.example.ai_meeting_summarizer.client.GroqClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GroqService {
    private final GroqClient groqClient;

    public GroqService(GroqClient groqClient) {
        this.groqClient = groqClient;
    }

    public String getSummary(String transcript, String instruction) {
        String prompt = String.format("""
            ROLE: You are an expert meeting summarizer.
            INSTRUCTION: %s
            FORMAT REQUIREMENTS:
            - Use markdown formatting
            - Include action items with owners
            - Highlight decisions
            
            MEETING TRANSCRIPT:
            %s
            """, instruction, transcript);

        return groqClient.generateResponse(prompt); // Remove apiKey parameter
    }

}