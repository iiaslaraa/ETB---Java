package modeloCompra;
public class Farmaceutico extends Funcionario{
    private String formacao;

    public String getFormacao() {
        return formacao;
    }

    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }
    //Construtor
    public Farmaceutico(String nome, int matricula, Double salario, String formacao){
        super(nome, matricula, salario);
        this.formacao = formacao;
    }
    public String toString(){
        return "\n Nome do Farmacêutico:" + getNome()+
                "\n Matrícula:" + getMatricula()+
                "\n Salário:" + getSalario()+
                "\n Formação:" + getFormacao();
    }
}
