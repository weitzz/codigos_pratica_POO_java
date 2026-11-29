import java.time.LocalDate;

public class Aluno extends Pessoa {
    private String matricula;
    private String curso;

    public Aluno(String nome, String identidade, LocalDate dataNascimento, String matricula, String curso) {
        super(nome, identidade, dataNascimento);
        setMatricula(matricula);
        setCurso(curso);
    }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = textoObrigatorio(matricula, "Matrícula"); }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = textoObrigatorio(curso, "Curso"); }

    @Override
    public void imprimirInformacoes() {
        System.out.println("Aluno | " + informacoesBasicas()
                + " | Matrícula: " + matricula + " | Curso: " + curso);
    }
}
