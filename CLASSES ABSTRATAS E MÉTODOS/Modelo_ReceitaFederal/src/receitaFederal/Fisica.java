package receitaFederal;
public class Fisica extends Pessoa{
    private String cpf;
    private ParaPessoaFisica paraPessoaFisica;

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public ParaPessoaFisica getParaPessoaFisica() {
        return paraPessoaFisica;
    }

    public void setParaPessoaFisica(ParaPessoaFisica paraPessoaFisica) {
        this.paraPessoaFisica = paraPessoaFisica;
    }
    //CONSTRUTOR
    public Fisica(String nome, Endereco endereco, String cpf, ParaPessoaFisica paraPessoaFisica) {
        super(nome, endereco);
        this.cpf = cpf;
        this.paraPessoaFisica = paraPessoaFisica;
    }
    public String toString(){
        return  "\n _________________________________" +
                "\n ......... Pessoa FÍSICA ........." +
                "\n Nome:" + getNome() +
                "\n CPF:" + getCpf() +
                "\n" + getEndereco() +
                "\n" + getParaPessoaFisica() +
                "\n _________________________________";
    }
}
