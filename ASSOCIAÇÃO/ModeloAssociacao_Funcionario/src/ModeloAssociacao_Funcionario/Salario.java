package ModeloAssociacao_Funcionario;
public class Salario {
    private Double valor;

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
    //Construtor
    public Salario(Double valor){
        this.valor = valor;
    }
    public String toString(){
        return  "\n          SALÁRIO        " +
                "\n Valor:" + getValor();
    }
}
