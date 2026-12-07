package com.chonnam.clu.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
public class PropertyConfigurer {

	@Bean
    @ConfigurationProperties("clu.files.path")
	public FilePathProperties propFilePath() {
        return new FilePathProperties();
    }
	
	@Bean
    @ConfigurationProperties("clu")
	public ServiceModeProperties propServiceMode() {
        return new ServiceModeProperties();
    }
}