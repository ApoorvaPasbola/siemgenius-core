//package com.siemens.siemgenius.service;
//
//import java.io.IOException;
//import java.lang.reflect.Type;
//import java.net.URISyntaxException;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//import java.util.List;
//
//import com.google.gson.Gson;
//import com.google.gson.GsonBuilder;
//import com.google.gson.JsonObject;
//import com.google.gson.reflect.TypeToken;
//import com.siemens.siemgenius.config.Configurations;
//import com.siemens.siemgenius.config.RestConfig;
//import com.siemens.siemgenius.model.dto.DataAndConfiguration;
//import lombok.extern.slf4j.Slf4j;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Import;
//import org.springframework.test.context.junit.jupiter.SpringExtension;
//import org.springframework.test.context.TestPropertySource;
//
//@ExtendWith(SpringExtension.class)
//@TestPropertySource(locations = "classpath:application.properties")
//@Import({ConfigurationService.class, Customizer.class, SmartDataService.class, Configurations.class, RestConfig.class })
//@Slf4j
//class CustomizerServiceTest
//{
//
//    @Autowired
//    Customizer underTest;
//    @Autowired
//    ConfigurationService configurationService;
//
//    @Autowired
//    SmartDataService service;
//
//    @Test
//    void execute() throws URISyntaxException, IOException
//    {
//        Gson gson = new GsonBuilder().setPrettyPrinting().create();
//        Type type = new TypeToken<DataAndConfiguration>() {
//        }.getType();
//
//        DataAndConfiguration dataAndConfiguration = gson.fromJson(Files
//            .newBufferedReader(
//                    Paths.get(ClassLoader.getSystemResource("data_and_configuration.json").toURI())), type);
//
//        configurationService.setDataAndConfiguration(dataAndConfiguration);
//        List<JsonObject> results = underTest.execute();
//        results.forEach(result -> {
//            log.info("Result :: \n {}", gson.toJson(result));
//        });
//        results = underTest.execute();
//        results.forEach(result -> {
//            log.info("Result :: \n {}", gson.toJson(result));
//        });
//    }
//}
