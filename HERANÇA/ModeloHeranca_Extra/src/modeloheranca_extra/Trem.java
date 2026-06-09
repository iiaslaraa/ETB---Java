package modeloheranca_extra;
public class Trem extends Ferroviario {
    private Double peso;
    private Double horaEmbarque;
    private Double horaDesembarque;

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getHoraEmbarque() {
        return horaEmbarque;
    }

    public void setHoraEmbarque(Double horaEmbarque) {
        this.horaEmbarque = horaEmbarque;
    }

    public Double getHoraDesembarque() {
        return horaDesembarque;
    }

    public void setHoraDesembarque(Double horaDesembarque) {
        this.horaDesembarque = horaDesembarque;
    }
    //Construtor
    public Trem(String tipo, String combustivel, String tipoTransportacao, Double peso,
            Double horaEmbarque, Double horaDesembarque){
        super(tipo, combustivel, tipoTransportacao);
        this.peso = peso;
        this.horaEmbarque = horaEmbarque;
        this.horaDesembarque = horaDesembarque;
    }
}
