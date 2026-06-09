package escola;
public class Curso {
    private String nome;
    private int cargaHoraria;
    private Professor professor;
    private Disciplina disciplina;
    private Turma turma;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }
   //Construtor
    public Curso(String nome, int cargaHoraria, Professor professor, Disciplina disciplina, Turma turma){
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.professor = professor;
        this.disciplina = disciplina;
        this.turma = turma;
    }
    public String toString(){
        return "\n" +
                " >>>> DADOS DO CURSO <<<<" +
                "\n Nome do Curso:" + getNome()+
                "\n Carga Horária:" + getCargaHoraria()+
                "\n" +
                "\n >>> Professor do Curso <<<" + getProfessor() +
                "\n" +
                "\n >>> Disciplina do Curso <<<" + getDisciplina() +
                "\n Turma:" + getTurma();
    }
}
