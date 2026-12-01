package br.com.faculdade.tarefas;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

/** Metadados públicos da documentação OpenAPI da API de tarefas. */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API de Tarefas",
                version = "1.0.0",
                description = "API REST para criação, consulta, atualização e exclusão de tarefas.",
                contact = @Contact(name = "Projeto acadêmico", url = "https://github.com/weitzz/codigos_pratica_POO_java")
        ),
        servers = @Server(url = "http://localhost:8080", description = "Ambiente local de desenvolvimento")
)
public class OpenApiConfig { }

