package interface_4;
public class Cliente implements InterQtdProduto{
    private String nome;
    private String cpf;
    private Vendedor vendedor;
    private Sandalia sandalia;
    private Tenis tenis;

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

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public Sandalia getSandalia() {
        return sandalia;
    }

    public void setSandalia(Sandalia sandalia) {
        this.sandalia = sandalia;
    }

    public Tenis getTenis() {
        return tenis;
    }

    public void setTenis(Tenis tenis) {
        this.tenis = tenis;
    }
    //CONSTRUTOR
    public Cliente(String nome, String cpf, Vendedor vendedor, Sandalia sandalia, Tenis tenis) {
        this.nome = nome;
        this.cpf = cpf;
        this.vendedor = vendedor;
        this.sandalia = sandalia;
        this.tenis = tenis;
    }
    public static Double totalPagar(){
        return ((QTDTENIS*(Tenis.precoTenis+(Tenis.precoTenis*0.27)))+(QTDSANDALIA*(Sandalia.precoSandalia+(Sandalia.precoSandalia*0.31))));
    }
    public String toString(){
        return "\n ________________________________" +
                "\n             CLIENTE        " +
                "\n ................................" +
                "\n Nome:" + getNome() +
                "\n CPF:" + getCpf() +
                "\n Total à Pagar:" + totalPagar() +
                "\n" + getVendedor() +
                "\n" + getTenis() +
                "\n" + getSandalia();
    }
}
