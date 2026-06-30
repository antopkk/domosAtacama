package main.java.com.domos.service_catalogo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${ms.personal.url}")
    private String personalUrl;

    @Bean
    public WebClient personalWebClient() {
        return WebClient.builder().baseUrl(personalUrl).build();
    }
}
