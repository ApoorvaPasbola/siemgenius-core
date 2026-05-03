package com.siemens.siemgenius.model.dto.openAi;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Usage {
    @JsonProperty("prompt_tokens")
    int promptTokens;
    @JsonProperty("completion_tokens")
    int completionTokens;
    @JsonProperty("total_tokens")
    int totalTokens;

}
