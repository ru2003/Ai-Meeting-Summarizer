package com.example.ai_meeting_summarizer.dto;

import lombok.Data;

@Data
public class EmailRequest {
    private String recipient;
    private String subject;
    private String body;
}
