package modeloBanco;
public class Fisica extends Pessoa{
    private String cpf;
    
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    //Construtor

    public Fisica(String nome, String telefone, Double saldo, Double limite, Double valorGasto, 
            Conta conta, CartaoCredito cartaoCredito, Endereco endereco, String cpf) {
        super(nome, telefone, saldo, limite, valorGasto, conta, cartaoCredito, endereco);
        this.cpf = cpf;
    }
    public static Double saldoAtual(){
        return (saldo - valorGasto);
    }
    public String toString(){
        return  "\n ---------------------------" +
                "\n        PESSOA FÍSICA        " +
                "\n ---------------------------" +
                "\n Nome:" + getNome() +
                "\n CPF:" + getCpf() +
                "\n Telefone:" + getTelefone() +
                "\n" + getEndereco() +
                "\n Saldo:" + getSaldo() +
                "\n Limite:" + getLimite() +
                "\n Valor Gasto:" + getValorGasto() +
                "\n" + getConta() +
                "\n" + getCartaoCredito() +
                "\n Saldo Atual:" + saldoAtual();
    }
}
