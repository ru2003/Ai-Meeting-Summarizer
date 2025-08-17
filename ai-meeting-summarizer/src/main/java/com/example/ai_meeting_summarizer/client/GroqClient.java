package com.example.ai_meeting_summarizer.client;

import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

@Component
public class GroqClient {
    private final String apiKey;
    private final String apiUrl = "https://api.groq.com/openai/v1/chat/completions";
    private final RestTemplate restTemplate;

    public GroqClient(@Value("${groq.api.key}") String apiKey) {
        this.apiKey = apiKey;
        this.restTemplate = new RestTemplate();
    }

    public String generateResponse(String prompt) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(apiKey);  // This is cleaner than manual "Bearer" concatenation
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Improved JSON formatting with proper escaping
            String requestBody = String.format("""
                {
                    "messages": [{
                        "role": "user",
                        "content": "%s"
                    }],
                    "model": "mixtral-8x7b-32768",
                    "temperature": 0.3,
                    "max_tokens": 1024
                }
                """.replace("\n", "").replace("    ", ""),
                    prompt.replace("\"", "\\\"")
                            .replace("\n", "\\n"));

            HttpEntity<String> request = new HttpEntity<>(requestBody, headers);

            // Using exchange() is better than postForEntity() for more control
            ResponseEntity<String> response = restTemplate.exchange(
                    apiUrl,
                    HttpMethod.POST,
                    request,
                    String.class
            );

            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Groq API returned: " + response.getStatusCode());
            }

            return extractContentFromResponse(response.getBody());
        } catch (Exception e) {
            throw new RuntimeException("Failed to call Groq API: " + e.getMessage(), e);
        }
    }

    private String extractContentFromResponse(String jsonResponse) {
        try {
            // Consider using Jackson or Gson for more robust parsing
            int start = jsonResponse.indexOf("\"content\":\"") + 11;
            int end = jsonResponse.indexOf("\"", start);
            return jsonResponse.substring(start, end)
                    .replace("\\n", "\n")
                    .replace("\\\"", "\"");
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse Groq response", e);
        }
    }
}