package com.example.ai_meeting_summarizer.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SummarizeRequest {
    @NotBlank(message = "Text cannot be blank")
    private String text;

    private String instruction = "Summarize key points"; // Default value
}