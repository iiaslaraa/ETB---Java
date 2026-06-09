package modelo_laticinio;
public class Atendente extends Funcionario implements InterGratificacao, InterValeAlimentacao{
    private int qtdAtendimentos;
    private ProdutorRural produtorRural;

    public int getQtdAtendimentos() {
        return qtdAtendimentos;
    }

    public void setQtdAtendimentos(int qtdAtendimentos) {
        this.qtdAtendimentos = qtdAtendimentos;
    }

    public ProdutorRural getProdutorRural() {
        return produtorRural;
    }

    public void setProdutorRural(ProdutorRural produtorRural) {
        this.produtorRural = produtorRural;
    }

    public Atendente(int qtdAtendimentos, ProdutorRural produtorRural, String nome, int matricula, 
            Double salario, Endereco endereco) {
        super(nome, matricula, salario, endereco);
        this.qtdAtendimentos = qtdAtendimentos;
        this.produtorRural = produtorRural;
    }
   public Double calculaSalarioFinal1(){
       return (salario + InterGratificacao.VALOR1 + InterValeAlimentacao.VALORUNICO+(qtdAtendimentos*0.01));
   }
    public String toString(){
        return  "\n ________________________" +
                "\n .....  ATENDENTE  ....." +
                "\n Nome:" + getNome() +
                "\n Matrícula:" + getMatricula() +
                "\n Salário:" + getSalario() +
                "\n SALÁRIO FINAL 1:" + calculaSalarioFinal1() +
                "\n Qtd de Atendimentos:" + getQtdAtendimentos() +
                "\n" + getEndereco() +
                "\n ________________________" +
                "\n" + getProdutorRural();
    }
}
