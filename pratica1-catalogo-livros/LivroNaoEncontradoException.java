public class LivroNaoEncontradoException extends Exception {
    private static final long serialVersionUID = 1L;

    public LivroNaoEncontradoException(String isbn) {
        super("Não foi encontrado livro com o ISBN " + isbn + ".");
    }
}
