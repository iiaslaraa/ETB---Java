package ModeloHeranca_4;
public class Professor extends Efetivo{
    
    private String graduacao;
    private String disciplinaAtuacao;
    private int tempoServico;

    public String getGraduacao() {
        return graduacao;
    }

    public void setGraduacao(String graduacao) {
        this.graduacao = graduacao;
    }

    public String getDisciplinaAtuacao() {
        return disciplinaAtuacao;
    }

    public void setDisciplinaAtuacao(String disciplinaAtuacao) {
        this.disciplinaAtuacao = disciplinaAtuacao;
    }

    public int getTempoServico() {
        return tempoServico;
    }

    public void setTempoServico(int tempoServico) {
        this.tempoServico = tempoServico;
    }
    //Construtor
    public Professor(String nome, String matricula, Double salario, String graduacao, String disciplinaAtuacao, int tempoServico){
        super (nome, matricula, salario);
        this.graduacao = graduacao;
        this.disciplinaAtuacao = disciplinaAtuacao;
        this.tempoServico = tempoServico;
    }
    public String toString(){
        return "\n Dados do Professor Efetivo:" +
        "\n Nome:" + getNome()+
        "\n Matrícula:" + getMatricula() +
        "\n Salário:" + getSalario() +
        "\n Graduação:" + getGraduacao()+
        "\n Disciplina em que atua:" + getDisciplinaAtuacao()+
        "\n Tempo de Serviço:" + getTempoServico();   
    }
}
