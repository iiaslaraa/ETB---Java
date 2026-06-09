package modelo_7;
public class Cliente {
    private String nome;
    private String cpf;
    private Produto produto;
    private Endereco endereco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
    //Construtor
    public Cliente(String nome, String cpf, Produto produto, Endereco endereco){
        this.nome = nome;
        this.cpf = cpf;
        this.produto = produto;
        this.endereco = endereco;
    }
    public String toString(){
        return "\n ...... CLIENTE ......" +
                "\n Nome:" + getNome()+
                "\n CPF:" + getCpf()+
                "\n Endereço do Cliente:" + getEndereco()+
                "\n" + getProduto(); 
        
    }
}
