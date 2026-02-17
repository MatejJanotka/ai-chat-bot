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
public class ResponseAIChatDto {
    private List<CandidateAIChatDto> candidates;
    private UsageMetadataAIChatDto usageMetadata;
    private String modelVersion;
    private String responseID;
}
