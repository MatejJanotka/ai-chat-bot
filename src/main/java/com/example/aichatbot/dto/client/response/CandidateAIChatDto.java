package com.example.aichatbot.dto.client.response;

import com.example.aichatbot.dto.client.common.ContentAIChatDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CandidateAIChatDto {
    private ContentAIChatDto content;
    private String finishReason;
    private Integer index;
}
