package shopping;
public class Atendente {
    private String nome;
    private int matricula;
    protected static Double salario;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }
    //CONSTRUTOR
    public Atendente(String nome, int matricula, Double salario) {
        this.nome = nome;
        this.matricula = matricula;
        this.salario = salario;
    }
    //MÉTODOS
    public static Double calculaSalarioFinal(){
        return (salario + (salario*0.08));
    }
    public String toString(){
        return  "\n ________________________" +
                "\n ...... ATENDENTE ......." +
                "\n Nome:" + getNome() +
                "\n Matrícula:" + getMatricula() +
                "\n ......................." +
                "\n SALÁRIO FINAL:" + calculaSalarioFinal() +
                "\n ________________________";
                
    }
}
