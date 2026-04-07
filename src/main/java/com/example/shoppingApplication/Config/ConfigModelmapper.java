package com.example.shoppingApplication.Config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigModelmapper {
    @Bean
    public ModelMapper model(){
        return new ModelMapper();
    }
}
