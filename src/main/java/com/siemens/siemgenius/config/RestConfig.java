package com.siemens.siemgenius.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
@Slf4j
public class RestConfig {

    @Value("${personal.openai.api.token}")
    private String personalOpenAiToken;

    @Bean
    public RestTemplate customRestTemplate() {RestTemplate restTemplate = new RestTemplate();
        restTemplate.getInterceptors().add((request, body, execution) -> {
            request.getHeaders().add("Authorization", "Bearer " + personalOpenAiToken);
            return execution.execute(request, body);
        });

        return restTemplate;
    }
}
