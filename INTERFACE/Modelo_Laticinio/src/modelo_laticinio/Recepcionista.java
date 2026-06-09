package modelo_laticinio;
public class Recepcionista extends Funcionario implements InterValeAlimentacao, InterGratificacao{
    private Double comissao;
    private Caminhao caminhao;

    public Double getComissao() {
        return comissao;
    }

    public void setComissao(Double comissao) {
        this.comissao = comissao;
    }

    public Caminhao getCaminhao() {
        return caminhao;
    }

    public void setCaminhao(Caminhao caminhao) {
        this.caminhao = caminhao;
    }

    public Recepcionista(Double comissao, Caminhao caminhao, String nome, int matricula, Double salario, Endereco endereco) {
        super(nome, matricula, salario, endereco);
        this.comissao = comissao;
        this.caminhao = caminhao;
    }
    public Double calculaSalarioFinal2(){
        return (salario + InterGratificacao.VALOR2 + InterValeAlimentacao.VALORUNICO+comissao);
    }
    public String toString(){
        return "\n    RECEPCIONISTA" +
                "\n Nome:" + getNome() +
                "\n Matrícula:" + getMatricula() +
                "\n Salário:" + getSalario() +
                "\n Comissão:" + getComissao() +
                "\n SALÁRIO FINAL 2:" + calculaSalarioFinal2() +
                "\n" + getEndereco() +
                "\n" + getCaminhao();
    }
}
