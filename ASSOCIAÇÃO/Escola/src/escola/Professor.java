package escola;
public class Professor {
    private String nome;
    private String disciplina;
    private Escola escola;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public Escola getEscola() {
        return escola;
    }

    public void setEscola(Escola escola) {
        this.escola = escola;
    }
    //Construtor
    public Professor(String nome, String disciplina, Escola escola){
        this.nome = nome;
        this.disciplina = disciplina;
        this.escola = escola;
    }
    public String toString(){
        return "\n Nome: " + getNome()+
                "\n Disciplina: " + getDisciplina()+
                "\n" +
                "\n >> Dados da Escola em que o PROFESSOR trabalha <<" + getEscola();
    }
}
