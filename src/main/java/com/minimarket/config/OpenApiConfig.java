package com.minimarket.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuracion global de la documentacion OpenAPI (metadatos de la API y
 * esquema de seguridad HTTP Basic para el boton "Authorize" de Swagger UI).
 */
@Configuration
public class OpenApiConfig {

    private static final String SECURITY_SCHEME_NAME = "basicAuth";

    @Bean
    public OpenAPI miniMarketOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API MiniMarket Plus")
                        .description("Documentacion de los microservicios del backend de MiniMarket Plus. "
                                + "Gestiona productos, categorias, carritos, inventario, ventas, detalles de venta y usuarios. "
                                + "Las respuestas incluyen enlaces dinamicos (HATEOAS) que permiten navegar entre los recursos "
                                + "sin conocer de antemano todas las rutas de la API.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Equipo MiniMarket Plus")
                                .email("equipo@minimarketplus.cl"))
                        .license(new License().name("Uso academico - Duoc UC")))
                // Aplica el esquema de seguridad de forma global a todos los endpoints
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
                .components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME, new SecurityScheme()
                                .name(SECURITY_SCHEME_NAME)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("basic")
                                .description("Autenticacion HTTP Basic. Usa las credenciales sembradas "
                                        + "(por ejemplo: usuario 'admin', contrasena 'admin123').")));
    }
}
