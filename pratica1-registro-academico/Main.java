import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Professor professora = new Professor(
                "Marina Costa", "DOC-102", LocalDate.of(1982, 4, 12),
                "Tecnologia", "Programação Orientada a Objetos");
        Aluno aluno1 = new Aluno(
                "Lucas Ferreira", "AL-201", LocalDate.of(2003, 7, 8),
                "2026-001", "Programação Java");
        Aluno aluno2 = new Aluno(
                "Beatriz Lima", "AL-202", LocalDate.of(2002, 11, 19),
                "2026-002", "Programação Java");

        Curso curso = new Curso("POO-101", "Programação Java");
        curso.atribuirProfessor(professora);
        curso.adicionarAluno(aluno1);
        curso.adicionarAluno(aluno2);
        curso.registrarNota(aluno1, 8.5);
        curso.registrarNota(aluno1, 9.0);
        curso.registrarNota(aluno2, 7.5);
        curso.registrarNota(aluno2, 8.0);

        System.out.println("=== Impressão polimórfica de pessoas ===");
        List<Pessoa> pessoas = List.of(aluno1, professora, aluno2);
        for (Pessoa pessoa : pessoas) {
            pessoa.imprimirInformacoes();
        }

        curso.imprimirDetalhesCurso();
    }
}
