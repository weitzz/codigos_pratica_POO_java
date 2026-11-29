import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Curso implements Avaliacao {
    private final String codigo;
    private String nome;
    private final List<Aluno> alunosMatriculados = new ArrayList<>();
    private final Map<String, List<Double>> notasPorMatricula = new HashMap<>();
    private Professor professorResponsavel;

    public Curso(String codigo, String nome) {
        this.codigo = textoObrigatorio(codigo, "Código do curso");
        setNome(nome);
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = Pessoa.textoObrigatorio(nome, "Nome do curso"); }
    public Professor getProfessorResponsavel() { return professorResponsavel; }
    public void atribuirProfessor(Professor professor) {
        this.professorResponsavel = Objects.requireNonNull(professor, "Professor obrigatório.");
    }

    public List<Aluno> getAlunosMatriculados() {
        return Collections.unmodifiableList(new ArrayList<>(alunosMatriculados));
    }

    public void adicionarAluno(Aluno aluno) {
        Objects.requireNonNull(aluno, "Aluno obrigatório.");
        if (alunosMatriculados.stream().anyMatch(a -> a.getMatricula().equals(aluno.getMatricula()))) {
            throw new IllegalArgumentException("Já existe um aluno com essa matrícula no curso.");
        }
        alunosMatriculados.add(aluno);
    }

    public boolean removerAluno(String matricula) {
        boolean removido = alunosMatriculados.removeIf(a -> a.getMatricula().equals(matricula));
        if (removido) {
            notasPorMatricula.remove(matricula);
        }
        return removido;
    }

    public void listarAlunos() {
        System.out.println("Alunos matriculados em " + nome + ":");
        if (alunosMatriculados.isEmpty()) {
            System.out.println("Nenhum aluno matriculado.");
            return;
        }
        alunosMatriculados.forEach(Aluno::imprimirInformacoes);
    }

    public void imprimirDetalhesCurso() {
        System.out.println("\n=== Relatório do curso ===");
        System.out.println("Código: " + codigo + " | Curso: " + nome);
        System.out.println("Professor responsável: " + (professorResponsavel == null
                ? "Não atribuído" : professorResponsavel.getNome()));
        listarAlunos();
        for (Aluno aluno : alunosMatriculados) {
            List<Double> notas = notasPorMatricula.get(aluno.getMatricula());
            if (notas != null && !notas.isEmpty()) {
                System.out.printf("Média de %s: %.2f%n", aluno.getNome(), calcularMedia(aluno));
            }
        }
    }

    @Override
    public void registrarNota(Aluno aluno, double nota) {
        Objects.requireNonNull(aluno, "Aluno obrigatório.");
        if (!Double.isFinite(nota) || nota < 0 || nota > 10) {
            throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
        }
        boolean matriculado = alunosMatriculados.stream()
                .anyMatch(a -> a.getMatricula().equals(aluno.getMatricula()));
        if (!matriculado) {
            throw new IllegalArgumentException("O aluno precisa estar matriculado neste curso.");
        }
        notasPorMatricula.computeIfAbsent(aluno.getMatricula(), chave -> new ArrayList<>()).add(nota);
    }

    @Override
    public double calcularMedia(Aluno aluno) {
        Objects.requireNonNull(aluno, "Aluno obrigatório.");
        List<Double> notas = notasPorMatricula.get(aluno.getMatricula());
        if (notas == null || notas.isEmpty()) {
            throw new IllegalStateException("Ainda não há notas registradas para o aluno.");
        }
        double soma = notas.stream().mapToDouble(Double::doubleValue).sum();
        return Math.round((soma / notas.size()) * 100.0) / 100.0;
    }

    private static String textoObrigatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " não pode ficar vazio.");
        }
        return valor.trim();
    }
}

