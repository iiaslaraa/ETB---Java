package escola;
public class Aluno {
    private String nome;
    private int idade;
    private Matricula matricula;
    private Disciplina disciplina;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Matricula getMatricula() {
        return matricula;
    }

    public void setMatricula(Matricula matricula) {
        this.matricula = matricula;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }
    //Construtor
    public Aluno(String nome, int idade, Matricula matricula, Disciplina disciplina){
        this.nome = nome;
        this.idade= idade;
        this.matricula = matricula;
        this.disciplina = disciplina;
    }
    public String toString(){
        return "\n >>>> DADOS DO ALUNO <<<<" +
                "\n Nome: " + getNome()+
                "\n Idade: " + getIdade()+
                "\n Disciplina: " + getDisciplina() +
                "\n" +
                "\n >>> DADOS da MATRÍCULA <<<" + getMatricula();
    }
}
