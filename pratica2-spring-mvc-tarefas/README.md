# API de tarefas — Spring MVC, JPA e testes

Aplicação REST sem front-end para cadastrar, listar, atualizar e excluir tarefas. O projeto demonstra a separação entre model, repository, service e controller usando Spring Boot, Spring MVC e Spring Data JPA.

## Requisitos

- JDK 17 ou superior
- Maven 3.6.3 ou superior

## Executar

Na pasta do projeto:

```bash
mvn spring-boot:run
```

A aplicação usa H2 em memória e inicia em `http://localhost:8080`.

## Documentação OpenAPI

Com a aplicação em execução, acesse `http://localhost:8080/swagger-ui.html` para explorar e experimentar os endpoints. O contrato gerado automaticamente está disponível em `http://localhost:8080/v3/api-docs` (JSON) e `http://localhost:8080/v3/api-docs.yaml` (YAML). O projeto usa Springdoc OpenAPI, que lê os endpoints Spring MVC, anotações e validações. Uma cópia pública revisada do contrato e um template reutilizável ficam na pasta `openapi/` do repositório.

## Endpoints

| Método | Caminho | Ação | Resposta principal |
| --- | --- | --- | --- |
| POST | `/tarefas` | Cadastra tarefa | `201 Created` e cabeçalho `Location` |
| GET | `/tarefas` | Lista tarefas | `200 OK` |
| PUT | `/tarefas/{id}` | Atualiza descrição e status | `200 OK` |
| DELETE | `/tarefas/{id}` | Exclui tarefa | `204 No Content` |

Exemplo de corpo JSON:

```json
{
  "descricao": "Estudar Spring MVC",
  "status": "PENDENTE"
}
```

Os status permitidos são `PENDENTE` e `CONCLUIDA`. Se o status for omitido na criação, será usado `PENDENTE`. Descrição vazia retorna `400`; operação sobre ID inexistente retorna `404`.

## Testes

```bash
mvn test
```

`TarefaServiceTest` cobre regras do serviço com Mockito. `TarefaControllerIntegrationTest` usa MockMvc e banco H2 para exercitar o ciclo CRUD HTTP, a validação e o erro de recurso inexistente. O workflow do GitHub Actions também executa `mvn test` com Java 21 em pushes e pull requests.

## Organização

- `model`: entidade JPA `Tarefa` e enum `StatusTarefa`.
- `repository`: persistência via `JpaRepository`.
- `service`: lógica de criação, consulta, atualização e exclusão.
- `web`: endpoints REST, validação do pedido e tratamento de erros.
- `src/test`: testes unitários e de integração.

O contrato e o template OpenAPI também estão em [`openapi/`](../openapi/README.md), com uma visualização pública ReDoc ligada no README daquela pasta.

