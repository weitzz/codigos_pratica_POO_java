public class LivroJaExistenteException extends Exception {
    private static final long serialVersionUID = 1L;

    public LivroJaExistenteException(String isbn) {
        super("Já existe um livro cadastrado com o ISBN " + isbn + ".");
    }
}
