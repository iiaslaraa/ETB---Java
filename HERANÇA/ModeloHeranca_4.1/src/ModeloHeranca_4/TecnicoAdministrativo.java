package ModeloHeranca_4;
public class TecnicoAdministrativo extends Efetivo {
    private String setor;
    private String escolaridade;

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public String getEscolaridade() {
        return escolaridade;
    }

    public void setEscolaridade(String escolaridade) {
        this.escolaridade = escolaridade;
    }
    //Construtor
    public TecnicoAdministrativo (String nome, String matricula, Double salario, String setor, String escolaridade){
        super (nome, matricula, salario);
        this.setor = setor;
        this.escolaridade = escolaridade;
    }
    public String toString(){
        return "\n Dados do Tecnico Administrativo:" +
        "\n Nome:" + getNome()+
        "\n Matrícula:" + getMatricula() +
        "\n Salário:" + getSalario() +
        "\n Setor:" + getSetor()+
        "\n Nível de Escolaridade:" + getEscolaridade();
        
    }
}
