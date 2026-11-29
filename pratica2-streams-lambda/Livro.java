import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/** Livro com os dados utilizados pelos relatórios funcionais. */
public class Livro implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String isbn;
    private final String titulo;
    private final String autor;
    private final String categoria;
    private final int anoPublicacao;
    private final BigDecimal preco;

    public Livro(String isbn, String titulo, String autor, String categoria,
                 int anoPublicacao, BigDecimal preco) {
        this.isbn = textoObrigatorio(isbn, "ISBN");
        this.titulo = textoObrigatorio(titulo, "Título");
        this.autor = textoObrigatorio(autor, "Autor");
        this.categoria = textoObrigatorio(categoria, "Categoria");
        if (anoPublicacao < 0) {
            throw new IllegalArgumentException("Ano de publicação inválido.");
        }
        this.anoPublicacao = anoPublicacao;
        this.preco = Objects.requireNonNull(preco, "Preço obrigatório.");
        if (preco.signum() < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        }
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getCategoria() { return categoria; }
    public int getAnoPublicacao() { return anoPublicacao; }
    public BigDecimal getPreco() { return preco; }

    private static String textoObrigatorio(String valor, String campo) {
        Objects.requireNonNull(valor, campo + " obrigatório.");
        String texto = valor.trim();
        if (texto.isEmpty()) throw new IllegalArgumentException(campo + " não pode ficar vazio.");
        return texto;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %d | R$ %s | %s",
                isbn, titulo, autor, anoPublicacao, preco.toPlainString(), categoria);
    }
}
