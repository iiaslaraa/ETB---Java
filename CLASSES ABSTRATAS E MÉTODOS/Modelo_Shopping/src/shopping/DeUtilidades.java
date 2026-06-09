package shopping;
public class DeUtilidades extends Loja{
    private int qtdProduto;
    private Cliente cliente;
    private Box box;

    public int getQtdProduto() {
        return qtdProduto;
    }

    public void setQtdProduto(int qtdProduto) {
        this.qtdProduto = qtdProduto;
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
    //CONSTRUTOR
    public DeUtilidades(int numero, String descricao, Atendente atendente, int qtdProduto, Cliente cliente, Box box) {
        super(numero, descricao, atendente);
        this.qtdProduto = qtdProduto;
        this.cliente = cliente;
        this.box = box;
    }
    public String toString(){
        return "\n ___________________________" +
                "\n ... LOJA DE UTILIDADES ..." +
                "\n Número:" + getNumero() +
                "\n Descrição:" + getDescricao() +
                "\n Quantidade de Produto:" + getQtdProduto() +
                "\n --------------------------" +
                "\n" + getAtendente() +
                "\n" + getCliente() +
                "\n" + getBox() +
                "\n __________________________";
    }
}
