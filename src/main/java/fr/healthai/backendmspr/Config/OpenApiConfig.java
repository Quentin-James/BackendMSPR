package fr.healthai.backendmspr.Config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Backend MSPR API",
                version = "v1",
                description = "Documentation OpenAPI des endpoints Diet, Gym et Nutrition.",
                contact = @Contact(name = "HealthAI"),
                license = @License(name = "Proprietary")
        )
)
public class OpenApiConfig {
}
