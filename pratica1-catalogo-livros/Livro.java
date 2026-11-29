import java.io.Serializable;
import java.util.Objects;

/** Livro cadastrado no catálogo. */
public class Livro implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String isbn;
    private final String titulo;
    private final String autor;

    public Livro(String isbn, String titulo, String autor) {
        this.isbn = textoObrigatorio(isbn, "ISBN");
        this.titulo = textoObrigatorio(titulo, "Título");
        this.autor = textoObrigatorio(autor, "Autor");
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }

    private static String textoObrigatorio(String valor, String campo) {
        Objects.requireNonNull(valor, campo + " obrigatório.");
        String normalizado = valor.trim();
        if (normalizado.isEmpty()) {
            throw new IllegalArgumentException(campo + " não pode ficar vazio.");
        }
        return normalizado;
    }

    @Override
    public String toString() {
        return "ISBN: " + isbn + " | Título: " + titulo + " | Autor: " + autor;
    }
}
