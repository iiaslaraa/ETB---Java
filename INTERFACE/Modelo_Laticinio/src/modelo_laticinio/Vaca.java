package modelo_laticinio;
public class Vaca extends Animal{
    private String raca;
    private int idade;
    private Bovino bovino;

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Bovino getBovino() {
        return bovino;
    }

    public void setBovino(Bovino bovino) {
        this.bovino = bovino;
    }

    public Vaca(String raca, int idade, Bovino bovino, String tipo, Double peso) {
        super(tipo, peso);
        this.raca = raca;
        this.idade = idade;
        this.bovino = bovino;
    }
    public Double calculaPesoReal(){
        return (peso -(peso*ProdutorRural.qtdLeite)+ idade);
    }
    public String toString(){
        return "\n ~~~~~~~  VACA  ~~~~~~~" +
                "\n Raça:" + getRaca() +
                "\n Idade:" + getIdade() +
                "\n Tipo:" + getTipo() +
                "\n Peso:" + getPeso() +
                "\n PESO REAL:" + calculaPesoReal() +
                "\n" + getBovino();
    }
}
