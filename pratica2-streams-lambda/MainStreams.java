import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class MainStreams {
    public static void main(String[] args) {
        CatalogoLivros catalogo = new CatalogoLivros();
        cadastrarExemplos(catalogo);
        RelatorioCatalogo relatorio = catalogo.gerarRelatorio();

        System.out.println(relatorio.gerarTexto());
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Filtrar por autor (Enter para ignorar): ");
            String autor = scanner.nextLine().trim();
            if (!autor.isEmpty()) {
                List<Livro> encontrados = relatorio.filtrarPorAutor(autor);
                imprimirLista("Livros de " + autor, encontrados);
            }

            System.out.print("Filtrar por ano inicial (Enter para ignorar): ");
            String inicio = scanner.nextLine().trim();
            if (!inicio.isEmpty()) {
                int anoInicial = Integer.parseInt(inicio);
                System.out.print("Ano final: ");
                int anoFinal = Integer.parseInt(scanner.nextLine().trim());
                imprimirLista("Livros publicados entre " + anoInicial + " e " + anoFinal,
                        relatorio.filtrarPorAno(anoInicial, anoFinal));
            }
        } catch (NumberFormatException erro) {
            System.out.println("Ano inválido. O relatório geral foi gerado normalmente.");
        }

        try {
            relatorio.exportar(Paths.get("relatorio-catalogo.txt"));
            System.out.println("Relatório exportado para relatorio-catalogo.txt.");
        } catch (IOException erro) {
            System.out.println("Não foi possível exportar o relatório: " + erro.getMessage());
        }
    }

    private static void cadastrarExemplos(CatalogoLivros catalogo) {
        Livro[] exemplos = {
            new Livro("9780000000001", "Estruturas de Dados", "Ana Lima", "Computação", 2021, new BigDecimal("89.90")),
            new Livro("9780000000002", "Java Essencial", "Bruno Reis", "Computação", 2023, new BigDecimal("119.50")),
            new Livro("9780000000003", "POO na Prática", "Ana Lima", "Programação", 2022, new BigDecimal("74.00")),
            new Livro("9780000000004", "Algoritmos", "Carla Souza", "Programação", 2019, new BigDecimal("62.90"))
        };
        for (Livro livro : exemplos) {
            try {
                catalogo.adicionarLivro(livro);
            } catch (LivroJaExistenteException erro) {
                System.out.println(erro.getMessage());
            }
        }
    }

    private static void imprimirLista(String titulo, List<Livro> livros) {
        System.out.println("\n" + titulo + ":");
        String linhas = livros.stream().map(livro -> "  - " + livro)
                .collect(Collectors.joining(System.lineSeparator()));
        System.out.println(linhas.isEmpty() ? "  (nenhum resultado)" : linhas);
    }
}
