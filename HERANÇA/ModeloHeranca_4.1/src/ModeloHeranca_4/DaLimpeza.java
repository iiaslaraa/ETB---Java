package ModeloHeranca_4;
public class DaLimpeza extends Temporario {
    private int idade;
    private String setor;

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }
    public DaLimpeza(String nome, int numeroContrato, int idade, String setor){
        super(nome, numeroContrato);
        this.idade = idade;
        this.setor = setor;
    }
    public String toString(){
        return "\n Dados da Limpeza:" +
        "\n Nome:" + getNome()+
        "\n Número do Contrato:" + getNumeroContrato()+
        "\n Idade:" + getIdade()+
        "\n Setor:" + getSetor();
        
    }
}
