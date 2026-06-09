package modeloheranca_2;
public class Pesado extends Veiculo {
    private String nome;
    private int capacidadeCarga;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(int capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }
    //CONSTRUTOR
    public Pesado (int chassi, int ano, String nome, int capacidadeCarga){
        super (chassi, ano);
        this.nome = nome;
        this.capacidadeCarga = capacidadeCarga;
    }         
    public String toString(){
        return "\n Dados do Veículo:" +
        "\n Chassi:" + getChassi()+
        "\n Ano:" + getAno()+
        "\n Nome:" + getNome()+
        "\n Capacidade de Carga:" + getCapacidadeCarga();
        
    }
}
