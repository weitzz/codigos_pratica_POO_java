public class EmprestimoIsento extends Emprestimo {
    public EmprestimoIsento(String titulo, int diasDeAtraso, double valorDiario) {
        super(titulo, diasDeAtraso, valorDiario);
    }

    @Override
    public double calcularMulta() {
        return 0.0;
    }
}
