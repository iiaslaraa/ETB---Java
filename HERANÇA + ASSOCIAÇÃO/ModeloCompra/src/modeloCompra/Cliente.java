package modeloCompra;
public class Cliente {
    private String nome;
    private String cpf;
    private String dataNascimento;
    private Pedido pedido;
    private Receita receita;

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

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Receita getReceita() {
        return receita;
    }

    public void setReceita(Receita receita) {
        this.receita = receita;
    }
    //Construtor
    public Cliente(String nome, String cpf, String dataNascimento, Pedido pedido, Receita receita){
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.pedido = pedido;
        this.receita = receita;
    }
    public String toString(){
        return "\n Nome do Cliente:" + getNome()+
                "\n CPF:" + getCpf()+
                "\n Data de Nascimento:" + getDataNascimento()+
                "\n"+
                "\n --- DADOS DO PEDIDO ---" +
                "\n Pedido:" + getPedido()+
                "\n"+
                "\n --- DADOS DA RECEITA ---" + getReceita();
    }
}
