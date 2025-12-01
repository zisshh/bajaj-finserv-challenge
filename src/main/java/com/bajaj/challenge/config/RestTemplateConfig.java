package com.bajaj.challenge.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Configuration class for HTTP client setup
 * Provides RestTemplate bean with reasonable timeout settings
 */
@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        // setting up connection timeouts so we don't hang forever
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(10000);  // 10 seconds to establish connection
        factory.setReadTimeout(30000);     // 30 seconds to read response

        return new RestTemplate(factory);
    }
}

