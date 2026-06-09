package modeloFuncionario;
public abstract class Funcionario {
    private String nome;
    private String matricula;
    private String endereco;
    private Patrao patrao;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Patrao getPatrao() {
        return patrao;
    }

    public void setPatrao(Patrao patrao) {
        this.patrao = patrao;
    }
    //Construtor

    public Funcionario(String nome, String matricula, String endereco, Patrao patrao) {
        this.nome = nome;
        this.matricula = matricula;
        this.endereco = endereco;
        this.patrao = patrao;
    }
    public abstract Double comissao();
    public abstract Double inss();
    public abstract Double salarioFinal();
    public abstract String toString();
}
