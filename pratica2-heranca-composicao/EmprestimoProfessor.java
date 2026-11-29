public class EmprestimoProfessor extends Emprestimo {
    public EmprestimoProfessor(String titulo, int diasDeAtraso, double valorDiario) {
        super(titulo, diasDeAtraso, valorDiario);
    }

    @Override
    public double calcularMulta() {
        // A regra depende da implementação herdada e da tarifa da superclasse.
        return super.calcularMulta() * 0.5;
    }
}
