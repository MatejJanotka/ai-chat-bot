package com.example.aichatbot.dto.client.common;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PartAIChatDto {
    private String text;
    private String thoughtSignature;

    public PartAIChatDto(String text) {
        this.text = text;
    }
}
