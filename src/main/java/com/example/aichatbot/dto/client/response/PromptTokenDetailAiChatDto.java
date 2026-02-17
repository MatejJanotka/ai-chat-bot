package com.example.aichatbot.dto.client.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PromptTokenDetailAiChatDto {
    private String modality;
    private Integer tokenCount;
}
