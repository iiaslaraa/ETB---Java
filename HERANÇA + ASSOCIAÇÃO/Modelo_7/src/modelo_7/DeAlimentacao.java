package modelo_7;
public class DeAlimentacao extends Loja{
    private String pais;
    private Cliente cliente;

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    //Construtor
    public DeAlimentacao(int numero, String descricao, Atendente atendente, String pais, Cliente cliente){
        super(numero, descricao, atendente);
        this.pais = pais;
        this.cliente = cliente;
    }
    public String toString(){
        return "\n ..... DE ALIMENTAÇÃO ....." +
                "\n Número:" + getNumero() +
                "\n Descrição:" + getDescricao() +
                "\n Atendente:" + getAtendente() +
                "\n País:" + getPais() +
                "\n Cliente:" + getCliente();
    }
}
