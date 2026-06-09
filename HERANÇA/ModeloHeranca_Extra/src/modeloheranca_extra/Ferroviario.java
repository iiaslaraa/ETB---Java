package modeloheranca_extra;
public class Ferroviario extends Transporte {
    private String tipoTransportacao;

    public String getTipoTransportacao() {
        return tipoTransportacao;
    }

    public void setTipoTransportacao(String tipoTransportacao) {
        this.tipoTransportacao = tipoTransportacao;
    }
    //Construtor
    public Ferroviario(String tipo, String combustivel, String tipoTransportacao){
        super(tipo, combustivel);
        this.tipoTransportacao = tipoTransportacao;
    }
}
