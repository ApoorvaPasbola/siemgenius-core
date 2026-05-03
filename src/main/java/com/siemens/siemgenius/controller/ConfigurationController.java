package com.siemens.siemgenius.controller;

import java.util.Optional;

import com.google.gson.Gson;
import com.siemens.siemgenius.model.dto.DataAndConfiguration;
import com.siemens.siemgenius.service.ConfigurationService;
import com.siemens.siemgenius.service.Customizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/configuration")
public class ConfigurationController
{
    @Autowired
    ConfigurationService configurationService;
    @Autowired
    Gson gson;

    @Autowired
    Customizer customizer;

    @GetMapping()
    public ResponseEntity getConfiguration()
    {
        return Optional.ofNullable(this.configurationService.getDataAndConfiguration())
                .map(dataAndConfiguration -> ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)
                        .body(gson.toJson(dataAndConfiguration))).orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PutMapping()
    public ResponseEntity putConfiguration(@RequestBody String requestBody)
    {
        DataAndConfiguration dataAndConfiguration = gson.fromJson(requestBody, DataAndConfiguration.class);
        this.customizer.setInitialRun(true);
        this.configurationService.setDataAndConfiguration(dataAndConfiguration);
        return ResponseEntity.accepted().build();
    }

}
