package modeloCompra;
public class Medicamento extends Produto{
    private String tarja;
    private String doenca;

    public String getTarja() {
        return tarja;
    }

    public void setTarja(String tarja) {
        this.tarja = tarja;
    }

    public String getDoenca() {
        return doenca;
    }

    public void setDoenca(String doenca) {
        this.doenca = doenca;
    }
    //Construtor
    public Medicamento(String nome, String codigo, Double preco, Fornecedor fornecedor, String tarja, String doenca){
        super(nome, codigo, preco, fornecedor);
        this.tarja = tarja;
        this.doenca = doenca;
    }
    public String toString(){
        return "\n Nome do Medicamento:" + getNome()+
                "\n Código:" + getCodigo()+
                "\n Preço:" + getPreco()+
                "\n Tarja:" + getTarja()+
                "\n Doença:" + getDoenca()+
                "\n" +
                "\n --- DADOS DO FORNECEDOR ---"+ getFornecedor();
    }
}
