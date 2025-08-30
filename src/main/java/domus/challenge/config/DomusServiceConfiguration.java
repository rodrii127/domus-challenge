package domus.challenge.config;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import domus.challenge.config.exception.mapper.BadRequestExceptionMapper;
import domus.challenge.config.exception.mapper.ConstraintViolationExceptionMapper;
import domus.challenge.config.exception.mapper.ServiceGeneralExceptionMapper;
import domus.challenge.resource.implementation.MoviesResource;
import io.swagger.v3.jaxrs2.SwaggerSerializers;
import io.swagger.v3.jaxrs2.integration.JaxrsOpenApiContextBuilder;
import io.swagger.v3.jaxrs2.integration.resources.OpenApiResource;
import io.swagger.v3.oas.integration.OpenApiConfigurationException;
import io.swagger.v3.oas.integration.SwaggerConfiguration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import jakarta.annotation.PostConstruct;

/**
 * Configuration class used to register resources, mappers and documentation in Jersey.
 */
@Configuration
public class DomusServiceConfiguration extends ResourceConfig {

    private final Environment environment;

    public DomusServiceConfiguration(Environment environment) {
        this.environment = environment;
        register(BadRequestExceptionMapper.class);
        register(ConstraintViolationExceptionMapper.class);
        register(ServiceGeneralExceptionMapper.class);
        register(MoviesResource.class);
    }

    @PostConstruct
    public void registerSwagger() {
        register(SwaggerSerializers.class);
        register(OpenApiResource.class);
        try {
            new JaxrsOpenApiContextBuilder<>()
                .application(this)
                .openApiConfiguration(buildSwaggerConfig())
                .buildContext(true);
        } catch (OpenApiConfigurationException exception) {
            throw new RuntimeException(exception.getMessage(), exception);
        }
    }

    private SwaggerConfiguration buildSwaggerConfig() {
        return new SwaggerConfiguration()
            .openAPI(buildOpenAPI())
            .prettyPrint(true)
            .resourcePackages(Stream.of(environment.getProperty("application.resource-package"))
                .collect(Collectors.toSet()));
    }

    private OpenAPI buildOpenAPI() {
        return new OpenAPI()
            .servers(List.of(new Server()
                .url(environment.getProperty("spring.jersey.application-path"))))
            .info(new Info()
                .title(environment.getProperty("application.title"))
                .description(environment.getProperty("application.description"))
                .version(environment.getProperty("application.version")));
    }
}