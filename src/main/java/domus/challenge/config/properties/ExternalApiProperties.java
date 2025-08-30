package domus.challenge.config.properties;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Properties class with related information from external APIs.
 */
@Configuration
@ConfigurationProperties(prefix = "domus.external-api")
public class ExternalApiProperties {

    private String retrieveMoviesUrl;
    private String retrieveMoviesTimeout;

    public ExternalApiProperties() {
        //No-args constructor
    }

    public String getRetrieveMoviesUrl() {
        return retrieveMoviesUrl;
    }

    public void setRetrieveMoviesUrl(String retrieveMoviesUrl) {
        this.retrieveMoviesUrl = retrieveMoviesUrl;
    }

    public String getRetrieveMoviesTimeout() {
        return retrieveMoviesTimeout;
    }

    public void setRetrieveMoviesTimeout(String retrieveMoviesTimeout) {
        this.retrieveMoviesTimeout = retrieveMoviesTimeout;
    }

    @JsonIgnore
    public Duration getDurationOfRetrieveMoviesTimeout() {
        return Duration.ofSeconds(Integer.parseInt(retrieveMoviesTimeout));
    }

    @Override
    public String toString() {
        return "ExternalApiProperties{" +
            "retrieveMoviesUrl='" + retrieveMoviesUrl + '\'' +
            '}';
    }
}