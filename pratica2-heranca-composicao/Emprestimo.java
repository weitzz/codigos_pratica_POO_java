public class Emprestimo {
    private final String titulo;
    protected final int diasDeAtraso;
    protected final double valorDiario;

    public Emprestimo(String titulo, int diasDeAtraso, double valorDiario) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título obrigatório.");
        }
        if (diasDeAtraso < 0 || valorDiario < 0) {
            throw new IllegalArgumentException("Atraso e tarifa não podem ser negativos.");
        }
        this.titulo = titulo;
        this.diasDeAtraso = diasDeAtraso;
        this.valorDiario = valorDiario;
    }

    public String getTitulo() { return titulo; }

    public double calcularMulta() {
        return diasDeAtraso * valorDiario;
    }
}
