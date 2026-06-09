package modelo_laticinio;
public class Caminhao implements InterCombustivel{
    private String placa;
    private String descricao;
    private Double kmRodados;
    private Double qtdDieselGastos;
    private Ovino ovino;
    private Bovino bovino;

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getKmRodados() {
        return kmRodados;
    }

    public void setKmRodados(Double kmRodados) {
        this.kmRodados = kmRodados;
    }

    public Double getQtdDieselGastos() {
        return qtdDieselGastos;
    }

    public void setQtdDieselGastos(Double qtdDieselGastos) {
        this.qtdDieselGastos = qtdDieselGastos;
    }

    public Ovino getOvino() {
        return ovino;
    }

    public void setOvino(Ovino ovino) {
        this.ovino = ovino;
    }

    public Bovino getBovino() {
        return bovino;
    }

    public void setBovino(Bovino bovino) {
        this.bovino = bovino;
    }

    public Caminhao(String placa, String descricao, Double kmRodados, Double qtdDieselGastos, Ovino ovino, Bovino bovino) {
        this.placa = placa;
        this.descricao = descricao;
        this.kmRodados = kmRodados;
        this.qtdDieselGastos = qtdDieselGastos;
        this.ovino = ovino;
        this.bovino = bovino;
    }
    public Double calculaAutonomia(){
        return (qtdDieselGastos/kmRodados);
    }
    public Double calculaValorGasto(){
        return (calculaAutonomia()*InterCombustivel.VALORDIESEL);
    }
    public String toString(){
        return "\n    CAMINHÃO   " +
                "\n Placa:" + getPlaca() +
                "\n Descrição:" + getDescricao() +
                "\n KM Rodados:" + getKmRodados() +
                "\n Qtd Diesel Gastos:" + getQtdDieselGastos() +
                "\n AUTONOMIA:" + calculaAutonomia() +
                "\n VALOR GASTO:" + calculaValorGasto() +
                "\n" + getOvino() +
                "\n" + getBovino();
    }
}
