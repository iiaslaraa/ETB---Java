package shopping;
public class DeCalcados extends Loja{
    private String tipoProduto;
    private Cliente cliente;

    public String getTipoProduto() {
        return tipoProduto;
    }

    public void setTipoProduto(String tipoProduto) {
        this.tipoProduto = tipoProduto;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    //CONSTRUTOR
    public DeCalcados(int numero, String descricao, Atendente atendente, String tipoProduto, Cliente cliente) {
        super(numero, descricao, atendente);
        this.tipoProduto = tipoProduto;
        this.cliente = cliente;
    }
    public String toString(){
        return "\n __________________________" +
                "\n ... LOJA DE CALÇADOS ..." +
                "\n Número:" + getNumero() +
                "\n Descrição:" + getDescricao() +
                "\n Tipo de Produto:" + getTipoProduto() +
                "\n -------------------------" +
                "\n" + getAtendente() +
                "\n" + getCliente() +
                "\n __________________________";
               
    }
}
