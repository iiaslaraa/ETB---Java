package modeloFuncionario;
public class Atendente extends Funcionario{
    private String sexo;
    private int idade;
    private Double salario;
    private AtendimentoEficaz atendimentoEficaz;

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public AtendimentoEficaz getAtendimentoEficaz() {
        return atendimentoEficaz;
    }

    public void setAtendimentoEficaz(AtendimentoEficaz atendimentoEficaz) {
        this.atendimentoEficaz = atendimentoEficaz;
    }
    //Construtor
    public Atendente(String sexo, int idade, Double salario, AtendimentoEficaz atendimentoEficaz, 
            String nome, String matricula, String endereco, Patrao patrao) {
        super(nome, matricula, endereco, patrao);
        this.sexo = sexo;
        this.idade = idade;
        this.salario = salario;
        this.atendimentoEficaz = atendimentoEficaz;
    }
    public Double comissao(){
        return (salario * 0.05);
    }
    public Double inss(){
        return (salario * 0.15);
    }
    public Double salarioFinal(){
        return (salario + comissao()-inss());
    }
    public String toString(){
        return "\n ........................." +
                "\n ------ ATENDENTE ------" +
                "\n Sexo:" + getSexo() +
                "\n Idade:" + getIdade() +
                "\n Salário:" + getSalario() +
                "\n .... Atendimento Eficaz ...." + getAtendimentoEficaz() +
                "\n Nome:" + getNome() +
                "\n Matrícula:" + getMatricula() +
                "\n Endereço:" + getEndereco() +
                "\n " + getPatrao()+
                "\n COMISSÃO:" + comissao() +
                "\n INSS:" + inss() +
                "\n SALÁRIO FINAL:" + salarioFinal();
    }
    
}
