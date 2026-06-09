package ModeloHeranca_2026;
public class Bolo extends Produto{
    private String nome;
    private Double peso;
    private Double preco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
    public Bolo(String dataFabricacao, String dataValidade, int codigo, String nome,
            Double peso, Double preco){
        super (dataFabricacao, dataValidade, codigo);
        this.nome = nome;
        this.peso = peso;
        this.preco = preco;
    }
    public String toString(){
        return "\n Dados do Produto:" +
        "\n Nome:" + getNome()+
        "\n Peso:" + getPeso()+
        "\n Preço:" + getPreco()+
        "\n Data de Fabricação:" + getDataFabricacao()+
        "\n Data de Validade:" + getDataValidade();
        
    }
}
