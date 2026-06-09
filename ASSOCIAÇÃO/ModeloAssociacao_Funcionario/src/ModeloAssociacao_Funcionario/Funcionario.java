package ModeloAssociacao_Funcionario;
public class Funcionario {
    private int matricula;
    private String nome;
    private Endereco endereco;
    private Salario salario;
    private Cargo cargo;
    private Formacao formacao;
    private Dependente dependente;

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Salario getSalario() {
        return salario;
    }

    public void setSalario(Salario salario) {
        this.salario = salario;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public Formacao getFormacao() {
        return formacao;
    }

    public void setFormacao(Formacao formacao) {
        this.formacao = formacao;
    }

    public Dependente getDependente() {
        return dependente;
    }

    public void setDependente(Dependente dependente) {
        this.dependente = dependente;
    }
    //Construtor

    public Funcionario(int matricula, String nome, Endereco endereco, Salario salario, 
            Cargo cargo, Formacao formacao, Dependente dependente) {
        this.matricula = matricula;
        this.nome = nome;
        this.endereco = endereco;
        this.salario = salario;
        this.cargo = cargo;
        this.formacao = formacao;
        this.dependente = dependente;
    }
    public String toString(){
        return  "\n =========================" +
                "\n -----  FUNCIONÁRIO  -----" +
                "\n Nome:" + getNome()+
                "\n Matrícula:" + getMatricula()+
                "\n -------------------------" +
                "" + getSalario() +
                "\n -------------------------" +
                "\n" +
                "\n _________________________" +
                "\n  ENDEREÇO do FUNCIONÁRIO " + getEndereco()+
                "\n _________________________" +
                "\n" + getDependente() +
                "\n _________________________" +
                "" + getCargo()+
                "\n ........................." +
                "\n _________________________" +
                "" + getFormacao()+
                "\n _________________________";
                
    }
}
