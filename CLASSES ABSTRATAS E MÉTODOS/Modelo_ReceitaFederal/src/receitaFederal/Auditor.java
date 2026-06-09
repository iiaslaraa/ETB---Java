package receitaFederal;
public class Auditor extends Funcionario{
    protected static Double gratificacao;
    private Auditoria auditoria;

    public Double getGratificacao() {
        return gratificacao;
    }

    public void setGratificacao(Double gratificacao) {
        this.gratificacao = gratificacao;
    }

    public Auditoria getAuditoria() {
        return auditoria;
    }

    public void setAuditoria(Auditoria auditoria) {
        this.auditoria = auditoria;
    }
    //CONSTRUTOR
    public Auditor(String nome, int matricula, Double salario, Endereco endereco, 
            Double gratificacao, Auditoria auditoria) {
        super(nome, matricula, salario, endereco);
        this.gratificacao = gratificacao;
        this.auditoria = auditoria;
    }
    //MÉTODO
    public Double calculaSalario(){
        return (Funcionario.salario + (Funcionario.salario*gratificacao) + gratificacao);
    }
    public String toString(){
        return  "\n ............ AUDITOR ............" +
                "\n Nome:" + getNome() +
                "\n Matrícula:" + getMatricula() +
                "\n Gratificação:" + getGratificacao() +
                "\n Salário:" + getSalario() +
                "\n" + getEndereco() +
                "\n" + getAuditoria()+
                "\n Cálculo SALÁRIO:" + calculaSalario() +
                "\n _________________________________";
    }
}
