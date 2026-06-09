package modeloFuncionario;
public class AtendimentoEficaz extends Curso{
    private int duracaoMeses;
    private int qtdProfessores;
    private int qtdAula;

    public int getDuracaoMeses() {
        return duracaoMeses;
    }

    public void setDuracaoMeses(int duracaoMeses) {
        this.duracaoMeses = duracaoMeses;
    }

    public int getQtdProfessores() {
        return qtdProfessores;
    }

    public void setQtdProfessores(int qtdProfessores) {
        this.qtdProfessores = qtdProfessores;
    }

    public int getQtdAula() {
        return qtdAula;
    }

    public void setQtdAula(int qtdAula) {
        this.qtdAula = qtdAula;
    }
    //Construtor

    public AtendimentoEficaz(int duracaoMeses, int qtdProfessores, int qtdAula, String nome, int codigo, Double valorHoraAula, Professor professor) {
        super(nome, codigo, valorHoraAula, professor);
        this.duracaoMeses = duracaoMeses;
        this.qtdProfessores = qtdProfessores;
        this.qtdAula = qtdAula;
    }
    public Double valorTotalDoCurso(){
        return (qtdAula * valorHoraAula);
    }
    public String toString(){
        return "\n Duração em Meses:" + getDuracaoMeses() +
                "\n Quantidade de Professores:" + getQtdProfessores() +
                "\n Quantidade de Aulas:" + getQtdAula() +
                "\n Nome:" + getNome() +
                "\n Cógigo:" + getCodigo() +
                "\n Valor por Hora da Aula:" + getValorHoraAula() +
                "\n" +
                "\n" + getProfessor();
    }
    
}
