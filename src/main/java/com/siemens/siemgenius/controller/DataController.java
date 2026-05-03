package com.siemens.siemgenius.controller;

import com.google.gson.Gson;

import com.siemens.siemgenius.service.ConfigurationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.siemens.siemgenius.service.Customizer;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/")
public class DataController
{

    @Autowired
    Customizer customizerService;

    @Autowired
    ConfigurationService configurationService;
    @Autowired
    Gson gson;

    @GetMapping("/data")
    public ResponseEntity getData()
    {
        if (this.configurationService.getDataAndConfiguration() != null)
        {
            return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)
                    .body(gson.toJson(customizerService.execute()));
        }
        else
        {
            return ResponseEntity.noContent().build();
        }

    }
}

