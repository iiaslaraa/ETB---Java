package interface_4;
public class DeSapatoFeminino extends Fornecedor implements InterImposto{
    private String faixaEtaria;

    public String getFaixaEtaria() {
        return faixaEtaria;
    }

    public void setFaixaEtaria(String faixaEtaria) {
        this.faixaEtaria = faixaEtaria;
    }
    //CONSTRUTOR
    public DeSapatoFeminino(String faixaEtaria, String nome, Double totalArrecadado) {
        super(nome, totalArrecadado);
        this.faixaEtaria = faixaEtaria;
    }
    public Double calculaImposto(){
        return (totalArrecadado*TARIFAF);
    }
    public String toString(){
        return "\n ________________________________" +
                "\n   FORNECEDOR DE SAPATO FEMININO " +
                "\n ................................" +
                "\n Nome:" + getNome() +
                "\n Faixa Etária:" + getFaixaEtaria() +
                "\n Total Arrecadado:" + getTotalArrecadado() +
                "\n IMPOSTO:" + calculaImposto();
    }
}
