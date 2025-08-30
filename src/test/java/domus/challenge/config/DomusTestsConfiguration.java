package domus.challenge.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import domus.challenge.config.properties.ExternalApiProperties;
import domus.challenge.service.MovieService;
import domus.challenge.service.external.MovieServiceCall;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import reactor.netty.http.client.HttpClient;

@Configuration
@EnableConfigurationProperties({ExternalApiProperties.class})
public class DomusTestsConfiguration {

    private final ExternalApiProperties externalApiProperties;

    public DomusTestsConfiguration(ExternalApiProperties externalApiProperties) {
        this.externalApiProperties = externalApiProperties;
    }

    @Bean
    public Validator validator() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            return factory.getValidator();
        }
    }

    @Bean
    public MovieService movieService() {
        return new MovieService(movieServiceCall());
    }

    @Bean
    public MovieServiceCall movieServiceCall() {
        return new MovieServiceCall(moviesWebClient());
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