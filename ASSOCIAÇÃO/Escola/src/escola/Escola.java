package escola;
public class Escola {
    private String nome;
    private int telefone;
    private Endereco endereco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getTelefone() {
        return telefone;
    }

    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
    //Construtor
    public Escola(String nome, int telefone, Endereco endereco){
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
    }
    public String toString(){
        return "\n Nome: " + getNome()+
                "\n Telefone: " + getTelefone()+
                "\n Endereço da Escola: " + getEndereco();
    }
}
