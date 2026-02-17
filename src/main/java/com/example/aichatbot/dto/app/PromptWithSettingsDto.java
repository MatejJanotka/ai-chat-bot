package com.example.aichatbot.dto.app;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PromptWithSettingsDto {
    private String prompt;
    private String systemPrompt;
    private Double topP;
    private Integer topK;
    private Double presencePenalty;
    private Double frequencyPenalty;
    private Double temperature;
    private boolean useSettings;
    private Instant timestamp;
}
