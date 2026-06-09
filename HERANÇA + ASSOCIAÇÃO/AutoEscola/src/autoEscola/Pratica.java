package autoEscola;
public class Pratica extends Aula{
    private String horario;
    private String local;
    private DeAulaPratica deAulaPratica;
    private Aluno aluno;

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public DeAulaPratica getDeAulaPratica() {
        return deAulaPratica;
    }

    public void setDeAulaPratica(DeAulaPratica deAulaPratica) {
        this.deAulaPratica = deAulaPratica;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
    //Construtor
    public Pratica(String data, String horario, String local, DeAulaPratica deAulaPratica, Aluno aluno){
        super(data);
        this.horario = horario;
        this.local = local;
        this.deAulaPratica = deAulaPratica;
        this.aluno = aluno;
    }
    public String toString(){
        return "\n Data:" + getData() +
                "\n Horário:" + getHorario() +
                "\n Local:" + getLocal() +
                "\n De Aula Prática:" + getDeAulaPratica() +
                "\n Aluno:" + getAluno();
    }
}
