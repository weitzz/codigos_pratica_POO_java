import java.time.LocalDate;
import java.util.Objects;

public abstract class Pessoa {
    private String nome;
    private String identidade;
    private LocalDate dataNascimento;

    protected Pessoa(String nome, String identidade, LocalDate dataNascimento) {
        setNome(nome);
        setIdentidade(identidade);
        setDataNascimento(dataNascimento);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = textoObrigatorio(nome, "Nome"); }

    public String getIdentidade() { return identidade; }
    public void setIdentidade(String identidade) { this.identidade = textoObrigatorio(identidade, "Identidade"); }

    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = Objects.requireNonNull(dataNascimento, "Data de nascimento obrigatória.");
    }

    protected String informacoesBasicas() {
        return "Nome: " + nome + " | Identidade: " + identidade + " | Nascimento: " + dataNascimento;
    }

    protected static String textoObrigatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " não pode ficar vazio.");
        }
        return valor.trim();
    }

    public abstract void imprimirInformacoes();
}
