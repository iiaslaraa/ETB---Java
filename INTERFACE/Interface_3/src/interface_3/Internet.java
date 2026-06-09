package interface_3;
public class Internet extends Servico implements InterHoraExtra{
    private Double valorHora;

    public Double getValorHora() {
        return valorHora;
    }

    public void setValorHora(Double valorHora) {
        this.valorHora = valorHora;
    }
    //CONSTRUTOR
    public Internet(Double valorHora, String nome) {
        super(nome);
        this.valorHora = valorHora;
    }
    //MÉTODOS
    public Double totalPagar(){
        return (valorHora*QTDHORAEXTRA);
    }
    public String toString(){
        return "\n ........  INTERNET  ........" +
                "\n Nome:" + getNome() +
                "\n Valor Hora:" + getValorHora() +
                "\n Total à Pagar:" + totalPagar();
    }
}
