# Prática 2 — Herança e composição em um sistema de empréstimos

## Conteúdo
- `Emprestimo`, `EmprestimoProfessor` e `EmprestimoIsento` demonstram uma hierarquia em que subclasses alteram a regra herdada.
- `EmprestimoComposicao` mantém dados do empréstimo e delega o cálculo a `RegraMulta`.
- `MultaPadrao`, `MultaProfessor` e `MultaIsenta` são políticas intercambiáveis.
- `MainComparacao` imprime as duas abordagens e troca a política do mesmo objeto em tempo de execução.

## Executar
Requer JDK 11 ou superior. No terminal, nesta pasta:

```text
javac *.java
java MainComparacao
```

A simulação com cinco dias de atraso e tarifa de R$ 2,00 apresenta multas de R$ 10,00 (padrão), R$ 5,00 (professor) e R$ 0,00 (isento); o mesmo empréstimo composto alterna entre as três regras. O exemplo usa `double` para manter o foco didático. Sistemas financeiros reais devem escolher uma representação decimal apropriada, como `BigDecimal`, e definir regras de arredondamento.
