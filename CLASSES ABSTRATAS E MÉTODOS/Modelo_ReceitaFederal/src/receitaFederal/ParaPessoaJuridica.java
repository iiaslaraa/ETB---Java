package receitaFederal;
public class ParaPessoaJuridica extends DeclaracaoImposto{
    private String observacao;

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
    //Construtor
    public ParaPessoaJuridica(int numero, int ano, Double valorDeclarado, Deducao deducao, 
            Pagamento pagamento, Bens bens, String observacao) {
        super(numero, ano, valorDeclarado, deducao, pagamento, bens);
        this.observacao = observacao;
    }
    // Métodos
    public static Double calculaParcial(){
        return (valorDeclarado + (Bens.valor*2) + Bens.calculaTarifacao());
    }
    public static Double calculaImpostoPessoaJuridica(){
        return (ParaPessoaJuridica.calculaParcial() - Deducao.calculaDeducao() + Pagamento.valor + valorDeclarado);
    }
    public String toString(){
        return  "\n _________________________________" +
                "\n ...... PARA PESSOA JURIDICA ....." +
                "\n Número:" + getNumero() +
                "\n Ano:" + getAno() +
                "\n Valor Declarado:" + getValorDeclarado() +
                "\n" + getDeducao() +
                "\n" + getPagamento() +
                "\n" + getBens() +
                "\n OBS.:" + getObservacao()+
                "\n ................................." +
                "\n PARCIAL:" + calculaParcial() +
                "\n IMPOSTO DA PESSOA JURÍDICA:" + calculaImpostoPessoaJuridica() +
                "\n _________________________________" +
                "\n";
    }
}
