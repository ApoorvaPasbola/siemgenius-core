package com.siemens.siemgenius.service;


import com.siemens.siemgenius.model.dto.openAi.Message;
import com.siemens.siemgenius.model.dto.openAi.OpenAiRequest;
import com.siemens.siemgenius.model.dto.openAi.OpenAiResponse;
import com.siemens.siemgenius.model.dto.openAi.ResponseFormat;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;

@Service
@Slf4j
public class SmartDataService {

    @Value("${openAi.model}")
    private String openAiModel;

    @Value("${openAi.url.endpoint}")
    private String openAiEndpoint;

    private final RestTemplate restTemplate;

    private static final Double TEMPERATURE = 0.3;

    private static final String PROMPT = "Give me a list of %s %s only in json format";

    public SmartDataService(@Qualifier("customRestTemplate") RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getSmartData(String key, String count) {
        var message = Collections.singletonList(
                Message.builder()
                        .role("user")
                        .content(String.format(PROMPT, count, key))
                        .build());
        OpenAiRequest aiRequest = OpenAiRequest.builder()
                .temperature(TEMPERATURE)
                .model(openAiModel)
                .responseFormat(ResponseFormat.builder().type("json_object").build())
                .messages(message)
                .build();
        /*
            Response from the OpenAI
         */
        log.info("Calling OpenAI to fetch response for prompt: {} ", key);
        ResponseEntity<OpenAiResponse> restCallResponse =
                this.restTemplate.postForEntity(openAiEndpoint, aiRequest,
                        OpenAiResponse.class);


        /*
            Handle Valid Response Status
         */
        if (HttpStatus.OK.equals(restCallResponse.getStatusCode())) {
            OpenAiResponse aiResponse = restCallResponse.getBody();

            assert aiResponse != null;
            if(aiResponse.getChoices().isEmpty())
                return "";

            return aiResponse.getChoices().get(0).getMessage().getContent();
        } else {
            log.error("Error while parsing ");
            return "";
        }
    }

}
