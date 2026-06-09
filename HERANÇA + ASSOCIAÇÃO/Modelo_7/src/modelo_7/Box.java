package modelo_7;
public class Box {
    private int numero;
    private String descricao;
    private Produto produto;
    private Locatario locatario;

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Locatario getLocatario() {
        return locatario;
    }

    public void setLocatario(Locatario locatario) {
        this.locatario = locatario;
    }
    //Construtor
    public Box(int numero, String descricao, Produto produto, Locatario locatario){
        this.numero = numero;
        this.descricao = descricao;
        this.produto = produto;
        this.locatario = locatario;
    }
    public String toString(){
        return "\n ...... BOX ......" +
                "\n Número:" + getNumero() +
                "\n Descrição:" + getDescricao() +
                "\n Produto:" + getProduto() +
                "\n Locatario:" + getLocatario();
    }
}
