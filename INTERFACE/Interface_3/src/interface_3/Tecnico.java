package interface_3;
public class Tecnico extends Pessoa implements InterSalario, InterHoraExtra{
    private String matricula;
    private Double gratificacao;
    private Equipamento equipamento;

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Double getGratificacao() {
        return gratificacao;
    }

    public void setGratificacao(Double gratificacao) {
        this.gratificacao = gratificacao;
    }

    public Equipamento getEquipamento() {
        return equipamento;
    }

    public void setEquipamento(Equipamento equipamento) {
        this.equipamento = equipamento;
    }

    public Tecnico(String matricula, Double gratificacao, Equipamento equipamento, String Cpf, String nome, Endereco endereco) {
        super(Cpf, nome, endereco);
        this.matricula = matricula;
        this.gratificacao = gratificacao;
        this.equipamento = equipamento;
    }
    public Double calculaSalario( ){
        return  SAL  +  gratificacao + (QTDHORAEXTRA*VALORHORAEXTRA);
    }
    public String toString(){
        return "\n ____________________________" +
                "\n ........  TÉCNICO  ........." +
                "\n Nome:" + getNome() +
                "\n CPF:" + getCpf() +
                "\n Matrícula:" + getMatricula() +
                "\n Gratificação:" + getGratificacao() +
                "\n SALÁRIO:" + calculaSalario() +
                "\n" + getEndereco() +
                "\n" + getEquipamento()+ 
                "\n ____________________________";
    }
}
