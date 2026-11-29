import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/** Catálogo em memória que alimenta os relatórios da prática. */
public class CatalogoLivros {
    private final Map<String, Livro> livrosPorIsbn = new HashMap<>();
    private final ArrayList<Livro> livros = new ArrayList<>();
    private final Set<String> isbns = new HashSet<>();

    public void adicionarLivro(Livro livro) throws LivroJaExistenteException {
        if (livro == null) throw new IllegalArgumentException("Livro obrigatório.");
        if (!isbns.add(livro.getIsbn())) throw new LivroJaExistenteException(livro.getIsbn());
        livrosPorIsbn.put(livro.getIsbn(), livro);
        livros.add(livro);
    }

    public Optional<Livro> buscarPorIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) throw new IllegalArgumentException("ISBN obrigatório.");
        return Optional.ofNullable(livrosPorIsbn.get(isbn.trim()));
    }

    public Livro removerLivro(String isbn) throws LivroNaoEncontradoException {
        if (isbn == null || isbn.trim().isEmpty()) throw new IllegalArgumentException("ISBN obrigatório.");
        String chave = isbn.trim();
        if (!isbns.remove(chave)) throw new LivroNaoEncontradoException(chave);
        Livro removido = livrosPorIsbn.remove(chave);
        livros.removeIf(livro -> livro.getIsbn().equals(chave));
        return removido;
    }

    public List<Livro> listarLivros() {
        return Collections.unmodifiableList(new ArrayList<>(livros));
    }

    public RelatorioCatalogo gerarRelatorio() {
        return new RelatorioCatalogo(livros);
    }
}
