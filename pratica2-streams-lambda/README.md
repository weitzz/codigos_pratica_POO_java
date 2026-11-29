# Prática 2 — Streams e Lambda para Relatórios de Dados

Projeto de console em Java com um catálogo de livros enriquecido com preço, categoria e ano de publicação. `RelatorioCatalogo` usa Streams, lambdas, `Comparator`, `reduce` e `Collectors` para calcular estatísticas, filtrar autores e intervalos de anos, agrupar livros por categoria e exportar um relatório em texto.

## Requisitos e execução

JDK 11 ou superior. Na pasta do projeto:

```text
javac *.java
java MainStreams
```

A demonstração cadastra quatro livros de exemplo, exibe as estatísticas, permite filtros por autor e ano e grava `relatorio-catalogo.txt` no diretório de execução. Os exemplos podem ser substituídos ou ampliados em `cadastrarExemplos`.

Os preços são representados por `BigDecimal` para evitar imprecisão binária em valores monetários. O cálculo da média usa escala de duas casas decimais e arredondamento `HALF_UP`.
