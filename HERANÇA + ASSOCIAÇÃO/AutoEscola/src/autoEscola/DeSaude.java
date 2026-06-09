package autoEscola;
public class DeSaude extends Exame{
    private String nomeMedico;
    private int qtdExames;
    private Laudo laudo;

    public String getNomeMedico() {
        return nomeMedico;
    }

    public void setNomeMedico(String nomeMedico) {
        this.nomeMedico = nomeMedico;
    }

    public int getQtdExames() {
        return qtdExames;
    }

    public void setQtdExames(int qtdExames) {
        this.qtdExames = qtdExames;
    }

    public Laudo getLaudo() {
        return laudo;
    }

    public void setLaudo(Laudo laudo) {
        this.laudo = laudo;
    }
    //Construtor
    public DeSaude(String nome, Aluno aluno, String nomeMedico, int qtdExames, Laudo laudo){
        super(nome, aluno);
        this.nomeMedico = nomeMedico;
        this.qtdExames = qtdExames;
        this.laudo = laudo;
    }
    public String toString(){
        return "\n Nome:" + getNome() +
                "\n Aluno:" + getAluno() +
                "\n Nome do Médico:" + getNomeMedico() +
                "\n Quantidade de Exames:" + getQtdExames() +
                "\n Laudo:" + getLaudo();
    }
}
