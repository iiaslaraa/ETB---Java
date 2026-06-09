package modeloFuncionario;
public abstract class Curso {
    private String nome;
    private int codigo;
    protected Double valorHoraAula;
    private Professor professor;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Double getValorHoraAula() {
        return valorHoraAula;
    }

    public void setValorHoraAula(Double valorHoraAula) {
        this.valorHoraAula = valorHoraAula;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
    //Construtor

    public Curso(String nome, int codigo, Double valorHoraAula, Professor professor) {
        this.nome = nome;
        this.codigo = codigo;
        this.valorHoraAula = valorHoraAula;
        this.professor = professor;
    }
    public abstract Double valorTotalDoCurso();
    public abstract String toString();
}
