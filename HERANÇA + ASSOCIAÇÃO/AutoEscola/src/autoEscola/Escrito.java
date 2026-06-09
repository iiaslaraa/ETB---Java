package autoEscola;
public class Escrito extends Exame{
    private int qtdQuestoes;
    private Double nota;
    private Agendamento agendamento;

    public int getQtdQuestoes() {
        return qtdQuestoes;
    }

    public void setQtdQuestoes(int qtdQuestoes) {
        this.qtdQuestoes = qtdQuestoes;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    public Agendamento getAgendamento() {
        return agendamento;
    }

    public void setAgendamento(Agendamento agendamento) {
        this.agendamento = agendamento;
    }
    //Construtor
    public Escrito(String nome, Aluno aluno, int qtdQuestoes, Double nota, Agendamento agendamento){
        super(nome, aluno);
        this.qtdQuestoes = qtdQuestoes;
        this.nota = nota;
        this.agendamento = agendamento;
    }
    public String toString(){
        return "\n Nome:" + getNome() +
                "\n Aluno:" + getAluno() +
                "\n Quantidade de Questões:" + getQtdQuestoes() +
                "\n Nota:" + getNota() +
                "\n Agendamento:" + getAgendamento();
    }
}
