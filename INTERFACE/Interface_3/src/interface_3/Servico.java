package interface_3;
public abstract class Servico {
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    //CONSTRUTOR
    public Servico(String nome) {
        this.nome = nome;
    }
    public abstract Double totalPagar();
    public abstract String toString();
}
