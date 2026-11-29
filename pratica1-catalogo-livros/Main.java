import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final Path ARQUIVO_PADRAO = Paths.get("catalogo-livros.dat");

    public static void main(String[] args) {
        CatalogoLivros catalogo = new CatalogoLivros();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean executando = true;
            while (executando) {
                mostrarMenu();
                String opcao = scanner.nextLine().trim();
                try {
                    switch (opcao) {
                        case "1": adicionar(scanner, catalogo); break;
                        case "2": buscar(scanner, catalogo); break;
                        case "3": remover(scanner, catalogo); break;
                        case "4": listar(catalogo); break;
                        case "5": salvar(catalogo); break;
                        case "6": catalogo = carregar(); break;
                        case "0": executando = false; break;
                        default: System.out.println("Opção inválida. Escolha um item do menu.");
                    }
                } catch (IllegalArgumentException | NullPointerException erro) {
                    System.out.println("Entrada inválida: " + erro.getMessage());
                }
            }
        }
        System.out.println("Programa encerrado.");
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Catálogo de livros ===");
        System.out.println("1 - Adicionar livro");
        System.out.println("2 - Buscar por ISBN");
        System.out.println("3 - Remover por ISBN");
        System.out.println("4 - Listar livros");
        System.out.println("5 - Salvar catálogo");
        System.out.println("6 - Carregar catálogo");
        System.out.println("0 - Sair");
        System.out.print("Opção: ");
    }

    private static void adicionar(Scanner scanner, CatalogoLivros catalogo) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        try {
            catalogo.adicionarLivro(new Livro(isbn, titulo, autor));
            System.out.println("Livro adicionado.");
        } catch (LivroJaExistenteException erro) {
            System.out.println(erro.getMessage());
        }
    }

    private static void buscar(Scanner scanner, CatalogoLivros catalogo) {
        System.out.print("ISBN para busca: ");
        String isbn = scanner.nextLine();
        Optional<Livro> encontrado = catalogo.buscarPorIsbn(isbn);
        System.out.println(encontrado.map(Livro::toString).orElse("Livro não encontrado."));
    }

    private static void remover(Scanner scanner, CatalogoLivros catalogo) {
        System.out.print("ISBN para remoção: ");
        String isbn = scanner.nextLine();
        try {
            System.out.println("Removido: " + catalogo.removerLivro(isbn));
        } catch (LivroNaoEncontradoException erro) {
            System.out.println(erro.getMessage());
        }
    }

    private static void listar(CatalogoLivros catalogo) {
        List<Livro> livros = catalogo.listarLivros();
        if (livros.isEmpty()) {
            System.out.println("O catálogo está vazio.");
            return;
        }
        livros.forEach(System.out::println);
        System.out.println("Total: " + catalogo.quantidade());
    }

    private static void salvar(CatalogoLivros catalogo) {
        try {
            catalogo.salvar(ARQUIVO_PADRAO);
            System.out.println("Catálogo salvo em " + ARQUIVO_PADRAO.toAbsolutePath());
        } catch (FileNotFoundException erro) {
            System.out.println("Arquivo ou diretório não encontrado: " + erro.getMessage());
        } catch (IOException erro) {
            System.out.println("Falha ao salvar o catálogo: " + erro.getMessage());
        }
    }

    private static CatalogoLivros carregar() {
        try {
            CatalogoLivros carregado = CatalogoLivros.carregar(ARQUIVO_PADRAO);
            System.out.println("Catálogo carregado. Livros: " + carregado.quantidade());
            return carregado;
        } catch (FileNotFoundException erro) {
            System.out.println("Arquivo ainda não existe: " + ARQUIVO_PADRAO.toAbsolutePath());
        } catch (ClassNotFoundException erro) {
            System.out.println("Classe necessária para ler o arquivo não foi encontrada.");
        } catch (IOException erro) {
            System.out.println("Falha ao carregar o catálogo: " + erro.getMessage());
        }
        return new CatalogoLivros();
    }
}
