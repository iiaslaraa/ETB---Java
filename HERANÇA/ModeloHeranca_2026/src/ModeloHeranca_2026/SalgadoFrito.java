package ModeloHeranca_2026;
public class SalgadoFrito extends Salgado{
    private String tipoDaMassa;

    public String getTipoDaMassa() {
        return tipoDaMassa;
    }

    public void setTipoDaMassa(String tipoDaMassa) {
        this.tipoDaMassa = tipoDaMassa;
    }
    //Construtor
    public SalgadoFrito(String dataFabricacao, String dataValidade, int codigo, 
            String nome, Double quantidade, String tipoDaMassa){
        super (dataFabricacao,dataValidade, codigo, nome, quantidade);
        this.tipoDaMassa = tipoDaMassa; 
    }
    public String toString(){
        return "\n Dados do Produto:" +
        "\n Nome:" + getNome()+
        "\n Código:" + getCodigo()+
        "\n Quantidade:" + getQuantidade()+
        "\n Tipo Da Massa:" + getTipoDaMassa()+
        "\n Data de Fabricação:" + getDataFabricacao()+
        "\n Data de Validade:" + getDataValidade();
        
    }
}
