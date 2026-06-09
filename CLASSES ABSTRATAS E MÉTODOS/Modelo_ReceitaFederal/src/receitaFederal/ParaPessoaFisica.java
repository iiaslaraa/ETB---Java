package receitaFederal;
public class ParaPessoaFisica extends DeclaracaoImposto{
    private Double multa;
    private Dependente dependente;

    public Double getMulta() {
        return multa;
    }

    public void setMulta(Double multa) {
        this.multa = multa;
    }

    public Dependente getDependente() {
        return dependente;
    }

    public void setDependente(Dependente dependente) {
        this.dependente = dependente;
    }
    //CONSTRUTOR
    public ParaPessoaFisica(int numero, int ano, Double valorDeclarado, Deducao deducao, 
            Pagamento pagamento, Bens bens, Double multa, Dependente dependente) {
        super(numero, ano, valorDeclarado, deducao, pagamento, bens);
        this.multa = multa;
        this.dependente = dependente;
    }
    public static Double calculaParcial(){
        return (valorDeclarado + Bens.valor + Bens.calculaTarifacao());
    }
    public static Double calculaDesconto(){
        return (valorDeclarado - Pagamento.calculaTaxa() - Deducao.calculaDeducao());
    }
    public static Double calculaImpostoPessoaFisica(){
        return (valorDeclarado + ParaPessoaFisica.calculaParcial() - ParaPessoaFisica.calculaDesconto());
    }
    public String toString(){
        return  "\n _________________________________" +
                "\n ....... PARA PESSOA FISICA ......" +
                "\n Número:" + getNumero() +
                "\n Ano:" + getAno() +
                "\n Valor Declarado:" + getValorDeclarado() +
                "\n" + getDeducao() +
                "\n" + getPagamento() +
                "\n" + getBens() +
                "\n Multa:" + getMulta() +
                "\n" + getDependente() +
                "\n ................................." +
                "\n PARCIAL:" + calculaParcial()+
                "\n DESCONTO:" + calculaDesconto() +
                "\n IMPOSTO DA PESSOA FÍSICA:" + calculaImpostoPessoaFisica() +
                "\n _________________________________";
    }
}
