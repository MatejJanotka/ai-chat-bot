package com.example.aichatbot.dto.client.common;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContentAIChatDto {
    private List<PartAIChatDto> parts;
    private String role;
}
