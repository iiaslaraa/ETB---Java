package interface_3;
public class Funcionario extends Pessoa implements InterComissao{
    private int matricula;
    private Double valorComissao; 

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public Double getValorComissao() {
        return valorComissao;
    }

    public void setValorComissao(Double valorComissao) {
        this.valorComissao = valorComissao;
    }
    //CONSTRUTOR
    public Funcionario(int matricula, Double valorComissao, String Cpf, String nome, Endereco endereco) {
        super(Cpf, nome, endereco);
        this.matricula = matricula;
        this.valorComissao = valorComissao;
    }
    //MÉTODOS
    public Double calculaSalComissao(){
        return SAL + valorComissao;
    }
    public String toString(){
        return "\n .......  FUNCIONÁRIO  ......" +
                "\n Nome:" + getNome() +
                "\n CPF:" + getCpf() +
                "\n Matrícula:" + getMatricula() +
                "\n Valor Comissão:" + getValorComissao() +
                "\n COMISSÃO Final:" + calculaSalComissao()+
                "\n" + getEndereco() +
                "\n ____________________________";
    }
}
