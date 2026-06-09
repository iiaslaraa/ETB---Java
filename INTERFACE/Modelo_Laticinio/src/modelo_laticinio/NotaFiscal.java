package modelo_laticinio;
public class NotaFiscal {
    private String data;
    private int numero;
    private Pagamento pagamento;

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

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public NotaFiscal(String data, int numero, Pagamento pagamento) {
        this.data = data;
        this.numero = numero;
        this.pagamento = pagamento;
    }
    public Double calculaValorNota(){
        return (ProdutorRural.calculaValorRecebido()+ PropriedadeRural.calculaImposto() + Pagamento.valorPagamento);
    }
    public String toString(){
        return "\n ----- NOTA  FISCAL -----" +
                "\n Data:" + getData() +
                "\n Número:" + getNumero() +
                "\n VALOR NOTA:" + calculaValorNota() +
                "\n" + getPagamento();
    }
}
