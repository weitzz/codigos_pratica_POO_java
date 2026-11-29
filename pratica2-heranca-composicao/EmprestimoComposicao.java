import java.util.Objects;

public class EmprestimoComposicao {
    private final String titulo;
    private final int diasDeAtraso;
    private final double valorDiario;
    private RegraMulta regraMulta;

    public EmprestimoComposicao(String titulo, int diasDeAtraso,
                                double valorDiario, RegraMulta regraMulta) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título obrigatório.");
        }
        if (diasDeAtraso < 0 || valorDiario < 0) {
            throw new IllegalArgumentException("Atraso e tarifa não podem ser negativos.");
        }
        this.titulo = titulo;
        this.diasDeAtraso = diasDeAtraso;
        this.valorDiario = valorDiario;
        this.regraMulta = Objects.requireNonNull(regraMulta, "Regra de multa obrigatória.");
    }

    public String getTitulo() { return titulo; }

    public void setRegraMulta(RegraMulta regraMulta) {
        this.regraMulta = Objects.requireNonNull(regraMulta, "Regra de multa obrigatória.");
    }

    public double calcularMulta() {
        return regraMulta.calcular(diasDeAtraso, valorDiario);
    }
}
