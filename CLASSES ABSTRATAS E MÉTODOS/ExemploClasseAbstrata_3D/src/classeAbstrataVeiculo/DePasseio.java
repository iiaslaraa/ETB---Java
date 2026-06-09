package classeAbstrataVeiculo;
public class DePasseio extends Veiculo{
    private String marca;
    private String descricao;
    private Montadora montadora;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Montadora getMontadora() {
        return montadora;
    }

    public void setMontadora(Montadora montadora) {
        this.montadora = montadora;
    }
    //Construtor
    public DePasseio(String placa, int ano, String cor, Double preco, Proprietario proprietario, String marca, String descricao, Montadora montadora){
            super(placa, ano, cor, preco, proprietario);
            this.marca = marca;
            this.descricao = descricao;
            this.montadora = montadora;
    }
    public Double ipva(){
        return (preco * 0.03);
    }
    public Double seguro(){
        return (preco * 0.015);
    }    
    public String toString(){
        return "\n ________________________________________" +
                "\n ---> DADOS DO VEÍCULO (DE PASSEIO) <---" +
                "\n ________________________________________" +
                "\n Marca: " + getMarca() +
                "\n PLaca: " + getPlaca() +
                "\n Ano: " + getAno() +
                "\n Cor: " + getCor() +
                "\n Descrição: " + getDescricao() +
                "\n" +
                "\n ........................................" +
                "\n --------  Montadora do Veículo  --------" + getMontadora() +
                "\n" +
                "\n ........................................" +
                "\n ------- Proprietário do Veículo  -------" + getProprietario() +
                "\n Preço: " + getPreco() +
                "\n Valor do IPVA: " + ipva() +
                "\n Valor do Seguro: " + seguro() +
                "\n ________________________________________";
    }
}