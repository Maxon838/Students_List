package com.example.skillboxsecondtask.configuration;

import com.example.skillboxsecondtask.ConditionalStarter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "app.create-students-on-startup", havingValue = "true", matchIfMissing = false)
public class Config {

    @Bean
    public ConditionalStarter callConditionalStarter() {
        return new ConditionalStarter();
    }

}
