import java.time.LocalDate;

public class Professor extends Pessoa {
    private String departamento;
    private String areaEspecializacao;

    public Professor(String nome, String identidade, LocalDate dataNascimento,
                     String departamento, String areaEspecializacao) {
        super(nome, identidade, dataNascimento);
        setDepartamento(departamento);
        setAreaEspecializacao(areaEspecializacao);
    }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) {
        this.departamento = textoObrigatorio(departamento, "Departamento");
    }

    public String getAreaEspecializacao() { return areaEspecializacao; }
    public void setAreaEspecializacao(String areaEspecializacao) {
        this.areaEspecializacao = textoObrigatorio(areaEspecializacao, "Área de especialização");
    }

    @Override
    public void imprimirInformacoes() {
        System.out.println("Professor | " + informacoesBasicas()
                + " | Departamento: " + departamento
                + " | Especialização: " + areaEspecializacao);
    }
}
