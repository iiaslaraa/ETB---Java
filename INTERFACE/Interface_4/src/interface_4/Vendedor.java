package interface_4;
public class Vendedor extends Funcionario implements InterCalculaSalario{
    private String setor;

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }
    //CONSTRUTOR
    public Vendedor(String setor, String matricula, String nome) {
        super(matricula, nome);
        this.setor = setor;
    }
    public Double salarioReceber(){
        return (SALARIO + (Cliente.totalPagar() * 0.15) + AUXTRANSPORTE );
    }
    public String toString(){
        return "\n ________________________________" +
                "\n             VENDEDOR    " +
                "\n ................................" +
                "\n Nome:" + getNome() +
                "\n Matrícula:" + getMatricula() +
                "\n Setor:" + getSetor() +
                "\n SALÁRIO À RECEBER:" + salarioReceber();
    }
}
