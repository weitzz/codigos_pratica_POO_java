public class MainComparacao {
    public static void main(String[] args) {
        int diasDeAtraso = 5;
        double valorDiario = 2.00;

        System.out.println("=== Implementação com herança ===");
        Emprestimo comum = new Emprestimo("Introdução à POO", diasDeAtraso, valorDiario);
        EmprestimoProfessor professor = new EmprestimoProfessor("Padrões de Projeto", diasDeAtraso, valorDiario);
        EmprestimoIsento isento = new EmprestimoIsento("Consulta local", diasDeAtraso, valorDiario);
        imprimir("Comum", comum.calcularMulta());
        imprimir("Professor", professor.calcularMulta());
        imprimir("Isento", isento.calcularMulta());

        System.out.println("\n=== Implementação com composição ===");
        EmprestimoComposicao emprestimo = new EmprestimoComposicao(
                "Padrões de Projeto", diasDeAtraso, valorDiario, new MultaProfessor());
        imprimir("Professor", emprestimo.calcularMulta());
        emprestimo.setRegraMulta(new MultaIsenta());
        imprimir("Mesmo empréstimo após troca para isenção", emprestimo.calcularMulta());
        emprestimo.setRegraMulta(new MultaPadrao());
        imprimir("Mesmo empréstimo após troca para regra padrão", emprestimo.calcularMulta());
    }

    private static void imprimir(String tipo, double valor) {
        System.out.printf("%-40s R$ %.2f%n", tipo + ":", valor);
    }
}
