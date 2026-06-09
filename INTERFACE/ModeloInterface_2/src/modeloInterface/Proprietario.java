package modeloInterface;
public class Proprietario {
    private String nome;
    private String endereco;
    private String cpf;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    //CONSTRUTOR
    public Proprietario(String nome, String endereco, String cpf) {
        this.nome = nome;
        this.endereco = endereco;
        this.cpf = cpf;
    }
    public String toString(){
        return "\n Nome:" + getNome() +
                "\n Endereço:" + getEndereco() +
                "\n CPF:" + getCpf();
    }
    
}
