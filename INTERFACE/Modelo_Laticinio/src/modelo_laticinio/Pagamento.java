package modelo_laticinio;
public class Pagamento {
    private String data;
    private int numero;
    protected static Double valorPagamento;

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

    public Double getValorPagamento() {
        return valorPagamento;
    }

    public void setValorPagamento(Double valorPagamento) {
        this.valorPagamento = valorPagamento;
    }

    public Pagamento(String data, int numero, Double valorPagamento) {
        this.data = data;
        this.numero = numero;
        this.valorPagamento = valorPagamento;
    }
    public String toString(){
        return "\n ''''''  PAGAMENTO  '''''" +
                "\n Data:" + getData() +
                "\n Número:" + getNumero() +
                "\n Valor do Pagamento:" + getValorPagamento();
    }
}
