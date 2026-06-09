package modeloCompra;
public class Compra {
    private String data;
    private int numero;
    private Double valor;
    private Pagamento pagamento;
    private Cliente cliente;

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    //Construtor
    public Compra(String data, int numero, Double valor, Pagamento pagamento, Cliente cliente){
        this.data = data;
        this.numero = numero;
        this.valor = valor;
        this.pagamento = pagamento;
        this.cliente = cliente;
    }
    public String toString(){
        return  "\n --- DADOS DA COMPRA ---"+
                "\n Data:" + getData()+
                "\n Número:" + getNumero()+
                "\n Pagamento:" + getPagamento()+
                "\n"+
                " --- DADOS DO CLIENTE ---"+
                "\n Cliente:" + getCliente()+
                "\n";
    }
}
