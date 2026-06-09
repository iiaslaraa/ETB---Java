package escola;
public class Turma {
    private String nome;
    private String turno;
    private Sala sala;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }
    //Construtor
    public Turma(String nome, String turno, Sala sala){
        this.nome = nome;
        this.turno = turno;
        this.sala = sala;
    }
    public String toString(){
        return "\n" +
                "\n >>> DADOS da TURMA <<<" +
                "\n Nome: " + getNome()+
                "\n Turno: " + getTurno()+
                "\n Sala: " + getSala();
    }
}
