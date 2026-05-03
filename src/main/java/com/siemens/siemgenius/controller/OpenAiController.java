package com.siemens.siemgenius.controller;

import com.siemens.siemgenius.service.SmartDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
@RequestMapping(value = "api/v1/openAi/smartData",produces = MediaType.APPLICATION_JSON_VALUE)
@Slf4j
public class OpenAiController {


    final SmartDataService service;

    public OpenAiController(SmartDataService service) {
        this.service = service;
    }

    @GetMapping
    public String submitOpenAiRequest(@RequestParam(name = "key") String key, @RequestParam(name = "count") String count) {
        var data = service.getSmartData(key, count);
        log.info("Returning response as {}",data);
        return data;
    }

}
