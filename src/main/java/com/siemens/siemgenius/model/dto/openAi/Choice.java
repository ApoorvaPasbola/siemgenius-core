package com.siemens.siemgenius.model.dto.openAi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class Choice {
    String logprobs;

    @JsonProperty("finish_reason")
    String finishReason;

    int index;
    @JsonProperty("message")
    Message message;
}
