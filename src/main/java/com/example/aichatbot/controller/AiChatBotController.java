package com.example.aichatbot.controller;

import com.example.aichatbot.dto.app.PromptWithSettingsDto;
import com.example.aichatbot.dto.app.ChatMessageDto;
import com.example.aichatbot.service.AIChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class AiChatBotController {

    private final AIChatService aiChatService;

    @PostMapping("/generate")
    public ChatMessageDto generateText(@RequestBody PromptWithSettingsDto requestDto) throws IOException, InterruptedException {
        return aiChatService.generateText(requestDto);
    }

    @GetMapping("/history")
    public List<ChatMessageDto> getChatHistory() {
        return aiChatService.getChatHistory();
    }

    @DeleteMapping("/history")
    public void clearChatHistory() {
        aiChatService.clearChatHistory();
    }
}
