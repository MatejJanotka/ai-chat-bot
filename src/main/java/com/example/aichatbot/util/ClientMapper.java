package com.example.aichatbot.util;

import com.example.aichatbot.dto.app.PromptWithSettingsDto;
import com.example.aichatbot.dto.app.ChatMessageDto;
import com.example.aichatbot.dto.client.common.ContentAIChatDto;
import com.example.aichatbot.dto.client.common.PartAIChatDto;
import com.example.aichatbot.dto.client.request.GenerationConfigAIChatDto;
import com.example.aichatbot.dto.client.request.RequestAIChatDto;

import java.util.ArrayList;
import java.util.List;

public class ClientMapper {

    public static RequestAIChatDto mapPromptWithSettingsToRequestAIChat(PromptWithSettingsDto request,
                                                                        List<ChatMessageDto> history) {

        if (request.getPrompt().isBlank()) {
            throw new IllegalArgumentException("prompt is required");
        }

        PartAIChatDto part = new PartAIChatDto(request.getPrompt());

        ContentAIChatDto contentAIChatDto = new ContentAIChatDto();
        contentAIChatDto.setParts(List.of(part));
        contentAIChatDto.setRole("user");

        RequestAIChatDto requestAIChatDto = new RequestAIChatDto();
        requestAIChatDto.setContents(new ArrayList<>(history.stream()
                .map(ClientMapper::mapChatMessageToContentAIChatDto).toList()));

        requestAIChatDto.getContents().add(contentAIChatDto);

        if (request.isUseSettings()) {
            GenerationConfigAIChatDto generationConfigAIChatDto = new GenerationConfigAIChatDto();
            generationConfigAIChatDto.setTemperature(request.getTemperature());
            generationConfigAIChatDto.setTopK(request.getTopK());

            generationConfigAIChatDto.setTopP(request.getTopP());
            generationConfigAIChatDto.setFrequencyPenalty(request.getFrequencyPenalty());
            generationConfigAIChatDto.setPresencePenalty(request.getPresencePenalty());

            requestAIChatDto.setGenerationConfig(generationConfigAIChatDto);

            setSystemPrompt(request.getSystemPrompt(), requestAIChatDto);
        }

        return requestAIChatDto;
    }

    public static void setSystemPrompt(String systemPrompt, RequestAIChatDto requestAIChatDto) {
        PartAIChatDto systemPart = new PartAIChatDto(systemPrompt);
        ContentAIChatDto systemContentAIChatDto = new ContentAIChatDto();
        systemContentAIChatDto.setParts(List.of(systemPart));
        requestAIChatDto.setSystemInstruction(systemContentAIChatDto);
    }

    private static ContentAIChatDto mapChatMessageToContentAIChatDto(ChatMessageDto chatMessage) {
        PartAIChatDto part = new PartAIChatDto(chatMessage.getMessageText());

        ContentAIChatDto contentAIChatDto = new ContentAIChatDto();
        contentAIChatDto.setParts(List.of(part));
        contentAIChatDto.setRole(chatMessage.getIsUserSent() ? "user" : "model");

        return contentAIChatDto;
    }
}
