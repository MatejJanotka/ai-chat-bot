package com.example.aichatbot.dto.client.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsageMetadataAIChatDto {
    private Integer promptTokenCount;
    private Integer candidatesTokenCount;
    private Integer totalTokensCount;
    private List<PromptTokenDetailAiChatDto> promptTokenDetails;
    private Integer thoughtsTokenCount;
}
