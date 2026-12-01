# Contratos OpenAPI

- `tarefas.yaml`: descrição pública da API de tarefas implementada no módulo Spring MVC.
- `template.yaml`: modelo genérico para adaptar a uma API própria. Substitua campos `[SUBSTITUIR]`, remova endpoints e políticas que não existirem e ajuste respostas, autenticação, exemplos e limites para refletirem o comportamento real.

## Visualizar a documentação publicada

- [Contrato OpenAPI YAML no GitHub](https://github.com/weitzz/codigos_pratica_POO_java/blob/main/openapi/tarefas.yaml)
- [Visualizar no ReDoc](https://redocly.github.io/redoc/?url=https%3A%2F%2Fraw.githubusercontent.com%2Fweitzz%2Fcodigos_pratica_POO_java%2F90ce2244c7370b79708ab0beb69b3039831c8273%2Fopenapi%2Ftarefas.yaml)

O ReDoc hospedado renderiza o arquivo YAML público do repositório. Para explorar chamadas interativas contra um servidor, execute a API localmente e use Swagger UI em `/swagger-ui.html`. O contrato produzido pela aplicação fica disponível em `/v3/api-docs` e `/v3/api-docs.yaml`.

## Validação

O workflow `tarefas-mvc.yml` testa a aplicação com Maven/Java e valida os dois documentos com Redocly CLI em push e pull request. Validação sintática não substitui revisão semântica: confirme se os exemplos, regras e respostas continuam iguais ao código.

