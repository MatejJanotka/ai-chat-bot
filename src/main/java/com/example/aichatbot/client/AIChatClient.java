package com.example.aichatbot.client;


import com.example.aichatbot.dto.client.request.RequestAIChatDto;
import com.example.aichatbot.dto.client.response.ResponseAIChatDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class AIChatClient {

    @Value("${gemini.api.key}")
    private String apiKey;

    private static final HttpClient CLIENT = HttpClient.newHttpClient();
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final String URL = "https://generativelanguage.googleapis.com/v1beta/models/";
    private static final String GEMINI_AI_MODEL = "gemini-2.5-flash-lite";


    public ResponseAIChatDto sendRequestToAiChat(RequestAIChatDto requestData) throws IOException, InterruptedException {
        String json = MAPPER.writeValueAsString(requestData);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL + GEMINI_AI_MODEL + ":generateContent"))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .header("Accept", "application/json")
                .header("x-goog-api-key", apiKey)
                .build();

        HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed : HTTP error code : " + response.statusCode() + "\nbody: " + response.body());
        }

        return MAPPER.readValue(response.body(), ResponseAIChatDto.class);
    }
}
