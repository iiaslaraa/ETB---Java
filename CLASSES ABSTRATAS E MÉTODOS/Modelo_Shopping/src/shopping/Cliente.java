package shopping;
public class Cliente {
    private String nome;
    private String cpf;
    protected static Double tarifa;
    private Endereco endereco;
    private Produto produto;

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

    public Double getTarifa() {
        return tarifa;
    }

    public void setTarifa(Double tarifa) {
        this.tarifa = tarifa;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
    //CONSTRUTOR
    public Cliente(String nome, String cpf, Double tarifa, Endereco endereco, Produto produto) {
        this.nome = nome;
        this.cpf = cpf;
        this.tarifa = tarifa;
        this.endereco = endereco;
        this.produto = produto;
    }
    public static Double calculaPrecoCliente(){
        return (Produto.calculaPrecoFinal() + tarifa);
    } 
    public String toString(){
        return "\n ________________________" +
                "\n ....... CLIENTE ......." +
                "\n Nome:" + getNome() +
                "\n CPF:" + getCpf() +
                "\n Tarifa:" + getTarifa() +
                "\n" + getEndereco() +
                "\n" + getProduto() +
                "\n ......................." +
                "\n PREÇO DO CLIENTE:" + calculaPrecoCliente() +
                "\n ________________________";
    }
}
