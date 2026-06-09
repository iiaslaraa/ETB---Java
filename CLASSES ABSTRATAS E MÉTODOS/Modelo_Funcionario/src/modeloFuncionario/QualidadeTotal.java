package modeloFuncionario;
public class QualidadeTotal extends Curso{
    private String turno;
    private int qtdAula;

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public int getQtdAula() {
        return qtdAula;
    }

    public void setQtdAula(int qtdAula) {
        this.qtdAula = qtdAula;
    }
    //Construtor

    public QualidadeTotal(String turno, int qtdAula, String nome, int codigo, Double valorHoraAula, Professor professor) {
        super(nome, codigo, valorHoraAula, professor);
        this.turno = turno;
        this.qtdAula = qtdAula;
    }
    public Double valorTotalDoCurso(){
        return (qtdAula * valorHoraAula);
    }
    public String toString(){
        return "\n ---- QUALIDADE TOTAL ----" +
                "\n Nome:" + getNome() +
                "\n Turno:" + getTurno() +
                "\n Quantidade de Aulas:" + getQtdAula () +
                "\n Código:" + getCodigo() +
                "\n Valor por Hora da Aula:" + getValorHoraAula() +
                "\n" +
                "\n" + getProfessor();
    }
}
