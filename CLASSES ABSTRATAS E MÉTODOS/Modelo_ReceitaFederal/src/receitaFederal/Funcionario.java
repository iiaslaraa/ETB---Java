package receitaFederal;
public abstract class Funcionario {
    private String nome;
    private int matricula;
    protected static Double salario;
    private Endereco endereco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
    //CONSTRUTOR
    public Funcionario(String nome, int matricula, Double salario, Endereco endereco) {
        this.nome = nome;
        this.matricula = matricula;
        this.salario = salario;
        this.endereco = endereco;
    }
    public abstract Double calculaSalario();
}
