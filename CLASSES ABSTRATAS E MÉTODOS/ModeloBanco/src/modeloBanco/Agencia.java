package modeloBanco;
public class Agencia {
    private String nome;
    private int numAgencia;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumAgencia() {
        return numAgencia;
    }

    public void setNumAgencia(int numAgencia) {
        this.numAgencia = numAgencia;
    }

    public Agencia(String nome, int numAgencia) {
        this.nome = nome;
        this.numAgencia = numAgencia;
    }
    public String toString(){
        return  "\n ---------------------------" +
                "\n           AGÊNCIA           " +
                "\n ---------------------------" +
                "\n Nome:" + getNome() +
                "\n Némero da Agência:" + getNumAgencia();
    } 
}
