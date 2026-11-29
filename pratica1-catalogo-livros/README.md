# Prática 1 — Catálogo de livros

Aplicativo de console em Java que gerencia livros por ISBN. O catálogo mantém um `HashMap` para localizar livros, um `ArrayList` para listagem e um `HashSet` para impedir ISBN duplicado. `Livro` e `CatalogoLivros` são serializáveis.

## Requisitos

JDK 11 ou superior.

## Compilar e executar

Abra o terminal nesta pasta e execute:

```text
javac *.java
java Main
```

O programa oferece opções para adicionar, buscar, remover e listar livros, além de salvar ou carregar o catálogo no arquivo `catalogo-livros.dat` do diretório de execução.

## Exceções

`LivroJaExistenteException` é lançada para ISBN duplicado e `LivroNaoEncontradoException` para remoção de ISBN ausente. As operações de arquivo tratam `FileNotFoundException`, `IOException` e, na desserialização, `ClassNotFoundException`.
