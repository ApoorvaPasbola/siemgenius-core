package com.siemens.siemgenius.model.dto.openAi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.util.List;


@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenAiResponse {

    String id;
    String object;
    Double created;
    String model;
    Usage usage;
    List<Choice> choices;
    @JsonProperty("system_fingerprint")
    String systemFingerprint;
}
