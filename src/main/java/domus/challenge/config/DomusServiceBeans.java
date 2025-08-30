package domus.challenge.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import domus.challenge.config.properties.ExternalApiProperties;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import reactor.netty.http.client.HttpClient;

/**
 * Configuration class to define every necessary bean in Domus API.
 */
@Configuration
public class DomusServiceBeans {

    private final ExternalApiProperties externalApiProperties;

    public DomusServiceBeans(ExternalApiProperties externalApiProperties) {
        this.externalApiProperties = externalApiProperties;
    }

    @Bean
    public Validator validator() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            return factory.getValidator();
        }
    }

    @Bean
    public WebClient moviesWebClient() {
        HttpClient httpClient = HttpClient.create()
            .responseTimeout(externalApiProperties.getDurationOfRetrieveMoviesTimeout());
        return WebClient.builder()
            .baseUrl(externalApiProperties.getRetrieveMoviesUrl())
            .clientConnector(new ReactorClientHttpConnector(httpClient))
            .build();
    }
}