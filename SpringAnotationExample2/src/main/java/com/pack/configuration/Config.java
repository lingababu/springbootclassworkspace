package com.pack.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.pack")
@PropertySource({"database.properties","email.properties"})
public class Config {

}
