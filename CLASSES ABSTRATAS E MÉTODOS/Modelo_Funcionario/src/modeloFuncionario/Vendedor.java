package modeloFuncionario;
public class Vendedor extends Funcionario{
    private String setor;
    private Double salario;
    private QualidadeTotal qualidadeTotal;

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public QualidadeTotal getQualidadeTotal() {
        return qualidadeTotal;
    }

    public void setQualidadeTotal(QualidadeTotal qualidadeTotal) {
        this.qualidadeTotal = qualidadeTotal;
    }
    //Construtor

    public Vendedor(String setor, Double salario, QualidadeTotal qualidadeTotal, 
            String nome, String matricula, String endereco, Patrao patrao) {
        super(nome, matricula, endereco, patrao);
        this.setor = setor;
        this.salario = salario;
        this.qualidadeTotal = qualidadeTotal;
    }
    public Double comissao(){
        return (salario * 0.25);
    }
    public Double inss(){
        return (salario * 0.15);
    }
    public Double salarioFinal(){
        return (salario + comissao()-inss());
    }
    public String toString(){
        return "\n ........................." +
                "\n ------- VENDEDOR -------" +
                "\n Setor:" + getSetor() +
                "\n Salário:" + getSalario() +
                "\n" + getQualidadeTotal() +
                "\n Nome:" + getNome() +
                "\n Matrícula:" + getMatricula() +
                "\n Endereço:" + getEndereco() +
                "\n" + getPatrao() ;
                
    }
}
