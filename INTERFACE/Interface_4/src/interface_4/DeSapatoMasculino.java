package interface_4;
public class DeSapatoMasculino extends Fornecedor implements InterImposto{
    private String estilo;
    private String telefone;

    public String getEstilo() {
        return estilo;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    //CONSTRUTOR
    public DeSapatoMasculino(String estilo, String telefone, String nome, Double totalArrecadado) {
        super(nome, totalArrecadado);
        this.estilo = estilo;
        this.telefone = telefone;
    }
    public Double calculaImposto(){
        return (totalArrecadado*TARIFAM);
    }
    public String toString(){
        return "\n ________________________________" +
                "\n  FORNECEDOR DE SAPATO MASCULINO " +
                "\n ................................" +
                "\n Nome:" + getNome() +
                "\n Telefone:" + getTelefone() +
                "\n Estilo:" + getEstilo() +
                "\n Total Arrecadado:" + getTotalArrecadado() +
                "\n IMPOSTO:" + calculaImposto();
    }
}
