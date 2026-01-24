package com.fitness.aiservice.service;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AIService {

    @Value("${GOOGLE_API_KEY}")
    private String key;

    @Value("${AI_MODEL}")
    private String model;

    private final Client client;

    public String getAIResponse(String prompt){
        GenerateContentResponse response =
                client.models.generateContent(
                        model,
                        prompt,
                        null);
        return response.text();
    }
}

