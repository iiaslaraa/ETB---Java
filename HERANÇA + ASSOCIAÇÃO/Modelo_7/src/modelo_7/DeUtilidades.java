package modelo_7;
public class DeUtilidades extends Loja{
    private int quantidadeProduto;
    private Cliente cliente;
    private Box box;

    public int getQuantidadeProduto() {
        return quantidadeProduto;
    }

    public void setQuantidadeProduto(int quantidadeProduto) {
        this.quantidadeProduto = quantidadeProduto;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Box getBox() {
        return box;
    }

    public void setBox(Box box) {
        this.box = box;
    }
    //Construtor
    public DeUtilidades(int numero, String descricao, Atendente atendente, int quantidadeProduto, Cliente cliente, Box box){
        super (numero, descricao, atendente);
        this.quantidadeProduto = quantidadeProduto;
        this.cliente = cliente;
        this.box = box;
    }
    public String toString(){
        return "\n .... DE UTILIDADES ...." +
                "\n Número:" + getNumero() +
                "\n Descricao:" + getDescricao() +
                "\n Atendente:" + getAtendente() +
                "\n Quantidade de Produto:" + getQuantidadeProduto()+
                "\n Cliente:" + getCliente() +
                "\n Box:" + getBox();
    }

}
