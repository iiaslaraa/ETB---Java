package modeloCompra;
public class Atendente extends Funcionario{
    private int idade;

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
    //Construtor
    public Atendente(String nome, int matricula, Double salario, int idade){
        super(nome, matricula, salario);
        this.idade = idade;
    }
    public String toString(){
        return "\n Nome do Atendente:" + getNome()+
                "\n Matrícula:" + getMatricula()+
                "\n Salário:" + getSalario()+
                "\n Idade:" + getIdade();
    }
}
