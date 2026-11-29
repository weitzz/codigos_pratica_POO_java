import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/** Catálogo com índices paralelos para busca rápida e listagem ordenada por inserção. */
public class CatalogoLivros implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<String, Livro> livrosPorIsbn = new HashMap<>();
    private final ArrayList<Livro> livros = new ArrayList<>();
    private final Set<String> isbns = new HashSet<>();

    public void adicionarLivro(Livro livro) throws LivroJaExistenteException {
        if (livro == null) {
            throw new IllegalArgumentException("Livro obrigatório.");
        }
        String isbn = livro.getIsbn();
        if (!isbns.add(isbn)) {
            throw new LivroJaExistenteException(isbn);
        }
        livrosPorIsbn.put(isbn, livro);
        livros.add(livro);
    }

    public Optional<Livro> buscarPorIsbn(String isbn) {
        return Optional.ofNullable(livrosPorIsbn.get(normalizarIsbn(isbn)));
    }

    public Livro removerLivro(String isbn) throws LivroNaoEncontradoException {
        String chave = normalizarIsbn(isbn);
        if (!isbns.remove(chave)) {
            throw new LivroNaoEncontradoException(chave);
        }
        Livro removido = livrosPorIsbn.remove(chave);
        livros.removeIf(livro -> livro.getIsbn().equals(chave));
        return removido;
    }

    public List<Livro> listarLivros() {
        return Collections.unmodifiableList(new ArrayList<>(livros));
    }

    public void salvar(Path arquivo) throws FileNotFoundException, IOException {
        try (ObjectOutputStream saida = new ObjectOutputStream(
                new FileOutputStream(arquivo.toFile()))) {
            saida.writeObject(this);
        }
    }

    public static CatalogoLivros carregar(Path arquivo)
            throws FileNotFoundException, IOException, ClassNotFoundException {
        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(arquivo.toFile()))) {
            Object objeto = entrada.readObject();
            if (!(objeto instanceof CatalogoLivros)) {
                throw new IOException("O arquivo não contém um catálogo de livros válido.");
            }
            return (CatalogoLivros) objeto;
        }
    }

    public int quantidade() {
        return livros.size();
    }

    private static String normalizarIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN não pode ficar vazio.");
        }
        return isbn.trim();
    }
}
