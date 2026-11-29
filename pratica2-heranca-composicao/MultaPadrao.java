public class MultaPadrao implements RegraMulta {
    @Override
    public double calcular(int diasDeAtraso, double valorDiario) {
        return diasDeAtraso * valorDiario;
    }
}
