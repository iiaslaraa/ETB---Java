package modeloInterface;
public class Palio extends Veiculo implements InterVeiculo, InterKm{
    private Double potencia;
    private int qtdVersoes;
    private Marca marca;

    public Double getPotencia() {
        return potencia;
    }

    public void setPotencia(Double potencia) {
        this.potencia = potencia;
    }

    public int getQtdVersoes() {
        return qtdVersoes;
    }

    public void setQtdVersoes(int qtdVersoes) {
        this.qtdVersoes = qtdVersoes;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }
    //CONSTRUTOR
    public Palio(Double potencia, int qtdVersoes, Marca marca, int ano, Double preco, Double km, Proprietario proprietario) {
        super(ano, preco, km, proprietario);
        this.potencia = potencia;
        this.qtdVersoes = qtdVersoes;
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
                "\n .... DADOS DO PALIO ...." +
                "\n Potência:" + getPotencia() +
                "\n Quantidade de Versões:" + getQtdVersoes() +
                "\n Ano:" + getAno() +
                "\n Preço:" + getPreco() +
                "\n KM:" + getKm() +
                "\n -------  MARCA  --------" + getMarca() +
                "\n ----   PRORIETÁRIO  ----" + getProprietario() +
                "\n IPVA:" + calculaIpva() +
                "\n METRO:" + calculaMetro() +
                "\n ________________________";
    }
}
