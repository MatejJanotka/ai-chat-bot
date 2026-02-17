package com.example.aichatbot.dto.client.request;

import com.example.aichatbot.dto.client.common.ContentAIChatDto;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequestAIChatDto {
    private List<ContentAIChatDto> contents;
    private GenerationConfigAIChatDto generationConfig;

    @JsonProperty("system_instruction")
    private ContentAIChatDto systemInstruction;
}
