package modeloFuncionario;
public class Professor {
    private String nome;
    private String matricula;
    private Qualificacao qualificacao;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Qualificacao getQualificacao() {
        return qualificacao;
    }

    public void setQualificacao(Qualificacao qualificacao) {
        this.qualificacao = qualificacao;
    }
    //Construtor
    public Professor(String nome, String matricula, Qualificacao qualificacao){
        this.nome = nome;
        this.matricula = matricula;
        this.qualificacao = qualificacao;
    }
    public String toString(){
        return "\n ........................." +
                "\n ------ PROFESSOR ------" +
                "\n Nome:" + getNome() +
                "\n Matrícula:" + getMatricula() +
                "\n" + getQualificacao();
    }
}
