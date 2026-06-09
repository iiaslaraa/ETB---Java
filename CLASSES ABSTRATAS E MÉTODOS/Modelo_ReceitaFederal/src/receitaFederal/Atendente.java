package receitaFederal;
public class Atendente extends Funcionario{
    private String setor;
    private Fisica fisica;

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public Fisica getFisica() {
        return fisica;
    }

    public void setFisica(Fisica fisica) {
        this.fisica = fisica;
    }
    //CONSTRUTOR
    public Atendente(String nome, int matricula, Double salario, Endereco endereco, String setor, Fisica fisica) {
        super(nome, matricula, salario, endereco);
        this.setor = setor;
        this.fisica = fisica;
    }
    //MÉTODO
    public Double calculaSalario(){
        return (salario + (salario*0.15));
    }
    public String toString(){
        return "\n ........... ATENDENTE ..........." +
                "\n Nome:" + getNome() +
                "\n Matrícula:" + getMatricula() +
                "\n Setor:" + getSetor() +
                "\n Salário:" + getSalario() +
                "\n" + getEndereco() +
                "\n" + getFisica()+
                "\n SALÁRIO:" + calculaSalario() +
                "\n _________________________________";
    }
}
