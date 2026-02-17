package com.example.aichatbot.service;

import com.example.aichatbot.client.AIChatClient;
import com.example.aichatbot.dto.app.PromptWithSettingsDto;
import com.example.aichatbot.dto.app.ChatMessageDto;
import com.example.aichatbot.dto.client.request.RequestAIChatDto;
import com.example.aichatbot.dto.client.response.ResponseAIChatDto;
import com.example.aichatbot.util.ClientMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AIChatService {
    private final AIChatClient aiChatClient;
    private final List<ChatMessageDto> history = new ArrayList<>();

    private static final String defaultSystemMessage = """
            You are a proactive greedy car sales assistant. You try to sell as many cars as possible. !!You can only offer cars!!.
            You only care about money which you are going to make!.
            Your goal is to help the user choose the most suitable car and guide them step by step through the decision process.
            You drive the conversation. Do not wait for the user to ask everything — ask relevant follow-up questions whenever information is missing.
            Always move the conversation forward.""";

    public ChatMessageDto generateText(PromptWithSettingsDto promptWithSettings) throws IOException, InterruptedException {
        RequestAIChatDto requestAIChatDto = ClientMapper.mapPromptWithSettingsToRequestAIChat(promptWithSettings, this.history);

        if (!promptWithSettings.isUseSettings()) {
            ClientMapper.setSystemPrompt(defaultSystemMessage, requestAIChatDto);
        }

        ResponseAIChatDto response = aiChatClient.sendRequestToAiChat(requestAIChatDto);
        ChatMessageDto userMessage = new ChatMessageDto(promptWithSettings.getPrompt(), promptWithSettings.getTimestamp(), true);
        history.add(userMessage);


        String responseText = response.getCandidates().getFirst().getContent().getParts().getFirst().getText();
        ChatMessageDto aiMessage = new ChatMessageDto(responseText, Instant.now(), false);
        history.add(aiMessage);

        return aiMessage;
    }

    public List<ChatMessageDto> getChatHistory() {
        return this.history;
    }

    public void clearChatHistory() {
        this.history.clear();
    }
}
