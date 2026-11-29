public class MultaProfessor implements RegraMulta {
    @Override
    public double calcular(int diasDeAtraso, double valorDiario) {
        return diasDeAtraso * valorDiario * 0.5;
    }
}
