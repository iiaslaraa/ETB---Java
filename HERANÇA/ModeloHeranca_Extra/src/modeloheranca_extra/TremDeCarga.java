package modeloheranca_extra;
public class TremDeCarga extends Trem {
    private String tipoDeCarga;
    private Double pesoCarga;

    public String getTipoDeCarga() {
        return tipoDeCarga;
    }

    public void setTipoDeCarga(String tipoDeCarga) {
        this.tipoDeCarga = tipoDeCarga;
    }

    public Double getPesoCarga() {
        return pesoCarga;
    }

    public void setPesoCarga(Double pesoCarga) {
        this.pesoCarga = pesoCarga;
    }
    public TremDeCarga(String tipo, String combustivel, String tipoTransportacao, Double peso,
            Double horaEmbarque, Double horaDesembarque, String tipoDeCarga, Double pesoCarga){
        super (tipo, combustivel, tipoTransportacao, peso,horaEmbarque, horaDesembarque);
        this.tipoDeCarga = tipoDeCarga;
        this.pesoCarga = pesoCarga;
    }
    public String toString(){
        return "\n Dados do Veículo (Trem De Carga):" +
        "\n Tipo:" + getTipo()+
        "\n Combustível:" + getCombustivel()+
        "\n Tipo de Transportação (Carga/Pessoa):" + getTipoTransportacao()+
        "\n Peso:" + getPeso()+
        "\n Hora de Embarque:" + getHoraEmbarque()+
        "\n Hora de Desembarque:" + getHoraDesembarque()+
        "\n Tipo De Carga:" + getTipoDeCarga()+
        "\n Peso da Carga:" + getPesoCarga();
    }
}
