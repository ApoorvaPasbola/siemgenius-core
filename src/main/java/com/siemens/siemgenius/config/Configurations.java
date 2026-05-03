package com.siemens.siemgenius.config;

import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;

@Configurable
public class Configurations
{

    @Bean
    public Gson gson(){
        return new Gson();
    }
}
