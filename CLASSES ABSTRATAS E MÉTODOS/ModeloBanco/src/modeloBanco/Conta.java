package modeloBanco;
public class Conta {
    private int numConta;
    private Double saldo;
    private Agencia agencia;
    private Transacao transacao;

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }

    public Transacao getTransacao() {
        return transacao;
    }

    public void setTransacao(Transacao transacao) {
        this.transacao = transacao;
    }

    public Conta(int numConta, Double saldo, Agencia agencia, Transacao transacao) {
        this.numConta = numConta;
        this.saldo = saldo;
        this.agencia = agencia;
        this.transacao = transacao;
    }
    public static Double saldoConta(){
        return (TransacaoCartao.saldoFuturo() - TransacaoCartao.valor);
    }
    public String toString(){
        return  "\n ---------------------------" +
                "\n            CONTA            " + 
                "\n ---------------------------" +
                "\n Número:" + getNumConta() +
                "\n Saldo:" + getSaldo() +
                "\n" + getAgencia() +
                "\n" + getTransacao() +
                "\n Saldo da Conta:" + saldoConta();
    } 
}
