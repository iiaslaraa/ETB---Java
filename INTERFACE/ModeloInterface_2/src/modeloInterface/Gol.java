package modeloInterface;
public class Gol extends Veiculo implements InterVeiculo, InterKm{
    private String modelo;
    private String cor;
    private Marca marca;

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }
    //CONSTRUTOR
    public Gol(String modelo, String cor, Marca marca, int ano, Double preco, Double km, Proprietario proprietario) {
        super(ano, preco, km, proprietario);
        this.modelo = modelo;
        this.cor = cor;
        this.marca = marca;
    }
    public Double calculaIpva(){
        return (preco*0.5);
    }
    public Double calculaMetro(){
        return (km*1000);
    }
    public String toString(){
        return  "\n ________________________" +
                "\n .... DADOS DO GOL  ...." +
                "\n Modelo:" + getModelo() +
                "\n Cor:" + getCor() +
                "\n Ano:" + getAno() +
                "\n Preço:" + getPreco() +
                "\n KM:" + getKm() +
                "\n -------  MARCA  -------" + getMarca() +
                "\n ----  PRORIETÁRIO  ----" + getProprietario() +
                "\n IPVA:" + calculaIpva() +
                "\n METRO:" + calculaMetro() +
                "\n ________________________";
    }
}
