# Prática 1 — Sistema de Registro Acadêmico

## Conteúdo
- `Pessoa` é abstrata e encapsula nome, identidade e data de nascimento.
- `Aluno` e `Professor` especializam `Pessoa` e sobrescrevem `imprimirInformacoes()`.
- `Curso` matricula/remove alunos, atribui professor, lista participantes, registra notas e calcula médias por meio da interface `Avaliacao`.
- `Main` demonstra uma lista polimórfica de pessoas e emite o relatório do curso.

## Executar
Requer JDK 11 ou superior. No terminal, nesta pasta:

```text
javac *.java
java Main
```

As notas e matrículas são mantidas em memória durante a execução; não há persistência em banco de dados.
