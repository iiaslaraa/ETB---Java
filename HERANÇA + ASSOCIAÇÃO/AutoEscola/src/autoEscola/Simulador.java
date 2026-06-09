package autoEscola;
public class Simulador {
    private int qtdPontos;
    private Agendamento agendamento;

    public int getQtdPontos() {
        return qtdPontos;
    }

    public void setQtdPontos(int qtdPontos) {
        this.qtdPontos = qtdPontos;
    }

    public Agendamento getAgendamento() {
        return agendamento;
    }

    public void setAgendamento(Agendamento agendamento) {
        this.agendamento = agendamento;
    }
    //Construtor
    public Simulador(int qtdPontos, Agendamento agendamento){
        this.qtdPontos = qtdPontos;
        this.agendamento = agendamento;
    }
    public String toString(){
        return "\n Quantidade de Pontos:" + getQtdPontos()+
                "\n Agendamento:" + getAgendamento();
    }
}
