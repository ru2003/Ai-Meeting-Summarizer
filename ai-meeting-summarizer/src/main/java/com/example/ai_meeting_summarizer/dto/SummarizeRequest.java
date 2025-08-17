package com.example.ai_meeting_summarizer.dto;


import lombok.Data;

@Data
public class SummarizeRequest {
    private String transcript;
    private String instruction;
}
