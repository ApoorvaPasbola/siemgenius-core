package com.siemens.siemgenius.model.dto.openAi;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OpenAiRequest {

    private String model;
    private List<Message> messages;
    private Double temperature;
    @JsonProperty("response_format")
    ResponseFormat responseFormat;

}
